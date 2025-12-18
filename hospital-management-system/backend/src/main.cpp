#include "../include/HospitalDB.h"
#include <iostream>
#include <sstream>
#include <string>
#include <vector>
#include <cstring>

using namespace std;

#ifdef _WIN32
    #include <winsock2.h>
    #include <ws2tcpip.h>
    #pragma comment(lib, "ws2_32.lib")
    typedef int socklen_t;
#else
    #include <sys/socket.h>
    #include <netinet/in.h>
    #include <unistd.h>
    #define closesocket close
    typedef int SOCKET;
    #define INVALID_SOCKET -1
    #define SOCKET_ERROR -1
#endif

// External data loader
void loadAllData(HospitalDB& db, const string& basePath);

class HTTPServer {
private:
    HospitalDB& db;
    SOCKET serverSocket;
    int port;
    
    string urlDecode(const string& str) {
        string result;
        for (size_t i = 0; i < str.length(); i++) {
            if (str[i] == '%' && i + 2 < str.length()) {
                int value;
                sscanf(str.substr(i + 1, 2).c_str(), "%x", &value);
                result += static_cast<char>(value);
                i += 2;
            } else if (str[i] == '+') {
                result += ' ';
            } else {
                result += str[i];
            }
        }
        return result;
    }
    
    string getQueryParam(const string& query, const string& param) {
        size_t pos = query.find(param + "=");
        if (pos == string::npos) return "";
        
        pos += param.length() + 1;
        size_t end = query.find('&', pos);
        if (end == string::npos) end = query.length();
        
        return urlDecode(query.substr(pos, end - pos));
    }
    
    string handleRequest(const string& method, const string& path, const string& query) {
        // CORS headers
        string corsHeaders = 
            "Access-Control-Allow-Origin: *\r\n"
            "Access-Control-Allow-Methods: GET, POST, OPTIONS\r\n"
            "Access-Control-Allow-Headers: Content-Type\r\n";
        
        if (method == "OPTIONS") {
            return "HTTP/1.1 200 OK\r\n" + corsHeaders + "\r\n";
        }
        
        stringstream response;
        
        // Routes
        if (path == "/api/patients") {
            auto patients = db.getAllPatients();
            response << "[";
            for (size_t i = 0; i < patients.size(); i++) {
                response << patients[i].toJSON();
                if (i < patients.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/patient") {
            string id = getQueryParam(query, "id");
            Patient patient;
            if (db.getPatient(id, patient)) {
                response << patient.toJSON();
            } else {
                response << "{\"error\":\"Patient not found\"}";
            }
        }
        else if (path == "/api/search-patients") {
            string name = getQueryParam(query, "name");
            auto patients = db.searchPatientsByName(name);
            response << "[";
            for (size_t i = 0; i < patients.size(); i++) {
                response << patients[i].toJSON();
                if (i < patients.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/doctors") {
            auto doctors = db.getAllDoctors();
            response << "[";
            for (size_t i = 0; i < doctors.size(); i++) {
                response << doctors[i].toJSON();
                if (i < doctors.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/doctors-by-specialization") {
            string spec = getQueryParam(query, "specialization");
            auto doctors = db.getDoctorsBySpecialization(spec);
            response << "[";
            for (size_t i = 0; i < doctors.size(); i++) {
                response << doctors[i].toJSON();
                if (i < doctors.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/appointments") {
            auto appointments = db.getAllAppointments();
            response << "[";
            for (size_t i = 0; i < appointments.size(); i++) {
                response << appointments[i].toJSON();
                if (i < appointments.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/appointments-by-patient") {
            string patientId = getQueryParam(query, "patientId");
            auto appointments = db.getAppointmentsByPatient(patientId);
            response << "[";
            for (size_t i = 0; i < appointments.size(); i++) {
                response << appointments[i].toJSON();
                if (i < appointments.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/emergency-queue") {
            auto emergency = db.getAllEmergencyPatients();
            response << "[";
            for (size_t i = 0; i < emergency.size(); i++) {
                response << emergency[i].toJSON();
                if (i < emergency.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/medical-records") {
            string patientId = getQueryParam(query, "patientId");
            auto records = patientId.empty() ? 
                db.getAllMedicalRecords() : 
                db.getMedicalRecordsByPatient(patientId);
            response << "[";
            for (size_t i = 0; i < records.size(); i++) {
                response << records[i].toJSON();
                if (i < records.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/procedures") {
            string patientId = getQueryParam(query, "patientId");
            auto procedures = patientId.empty() ? 
                db.getAllProcedures() : 
                db.getProceduresByPatient(patientId);
            response << "[";
            for (size_t i = 0; i < procedures.size(); i++) {
                response << procedures[i].toJSON();
                if (i < procedures.size() - 1) response << ",";
            }
            response << "]";
        }
        else if (path == "/api/shortest-path") {
            string from = getQueryParam(query, "from");
            string to = getQueryParam(query, "to");
            
            // Validate inputs
            if (from.empty() || to.empty()) {
                response << "{\"error\":\"Missing from or to parameter\",\"path\":[]}";
            } else {
                try {
                    auto path = db.findShortestPath(from, to);
                    response << "{\"path\":[";
                    for (size_t i = 0; i < path.size(); i++) {
                        response << "\"" << path[i] << "\"";
                        if (i < path.size() - 1) response << ",";
                    }
                    response << "],\"distance\":" << (path.empty() ? "0" : "1") << "}";
                } catch (...) {
                    response << "{\"error\":\"Path not found\",\"path\":[]}";
                }
            }
        }
        else if (path == "/api/stats") {
            response << "{"
                     << "\"patients\":" << db.getPatientCount() << ","
                     << "\"doctors\":" << db.getDoctorCount() << ","
                     << "\"appointments\":" << db.getAppointmentCount() << ","
                     << "\"emergencyQueue\":" << db.getEmergencyQueueSize()
                     << "}";
        }
        else {
            response << "{\"error\":\"Endpoint not found\"}";
        }
        
        string body = response.str();
        stringstream httpResponse;
        httpResponse << "HTTP/1.1 200 OK\r\n"
                     << corsHeaders
                     << "Content-Type: application/json\r\n"
                     << "Content-Length: " << body.length() << "\r\n"
                     << "\r\n"
                     << body;
        
        return httpResponse.str();
    }
    
    string getPostBody(const string& request) {
        size_t pos = request.find("\r\n\r\n");
        if (pos != string::npos) {
            return request.substr(pos + 4);
        }
        return "";
    }
    
    void handleClient(SOCKET clientSocket) {
        char buffer[8192] = {0};
        int bytesRead = recv(clientSocket, buffer, sizeof(buffer) - 1, 0);
        
        if (bytesRead > 0) {
            string request(buffer, bytesRead);
            
            // Parse HTTP request
            istringstream iss(request);
            string method, fullPath, httpVersion;
            iss >> method >> fullPath >> httpVersion;
            
            // Split path and query
            string path = fullPath;
            string query = "";
            size_t queryPos = fullPath.find('?');
            if (queryPos != string::npos) {
                path = fullPath.substr(0, queryPos);
                query = fullPath.substr(queryPos + 1);
            }
            
            // Handle POST requests
            if (method == "POST") {
                string body = getPostBody(request);
                string response = handlePostRequest(path, body);
                send(clientSocket, response.c_str(), response.length(), 0);
            } else {
                string response = handleRequest(method, path, query);
                send(clientSocket, response.c_str(), response.length(), 0);
            }
        }
        
        closesocket(clientSocket);
    }
    
    string handlePostRequest(const string& path, const string& body) {
        string corsHeaders = 
            "Access-Control-Allow-Origin: *\r\n"
            "Access-Control-Allow-Methods: GET, POST, OPTIONS\r\n"
            "Access-Control-Allow-Headers: Content-Type\r\n";
        
        stringstream response;
        
        try {
            if (path == "/api/add-patient") {
                // Parse JSON body (simple parser)
                Patient p;
                p.id = "P-" + to_string(db.getPatientCount() + 1);
            
            // Extract firstName  
            size_t namePos = body.find("\"name\":\"");
            if (namePos != string::npos) {
                namePos += 8;
                size_t endPos = body.find("\"", namePos);
                string fullName = body.substr(namePos, endPos - namePos);
                // Split into first and last name
                size_t spacePos = fullName.find(' ');
                if (spacePos != string::npos) {
                    p.firstName = fullName.substr(0, spacePos);
                    p.lastName = fullName.substr(spacePos + 1);
                } else {
                    p.firstName = fullName;
                    p.lastName = "";
                }
            }
            
            // Extract age (calculate birthdate)
            size_t agePos = body.find("\"age\":");
            if (agePos != string::npos) {
                agePos += 6;
                size_t endPos = body.find_first_of(",}", agePos);
                int age = stoi(body.substr(agePos, endPos - agePos));
                int year = 2025 - age;
                p.birthdate = to_string(year) + "-01-01";
            }
            
            // Extract gender
            size_t genderPos = body.find("\"gender\":\"");
            if (genderPos != string::npos) {
                genderPos += 10;
                size_t endPos = body.find("\"", genderPos);
                string gender = body.substr(genderPos, endPos - genderPos);
                p.gender = (gender == "Male" || gender == "M") ? "M" : "F";
            }
            
            // Extract city
            size_t cityPos = body.find("\"city\":\"");
            if (cityPos != string::npos) {
                cityPos += 8;
                size_t endPos = body.find("\"", cityPos);
                p.city = body.substr(cityPos, endPos - cityPos);
            }
            
            p.address = "";
            p.state = "MA";
            p.zip = "00000";
            p.race = "other";
            p.ethnicity = "nonhispanic";
            
            db.addPatient(p);
            response << p.toJSON();
        }
        else if (path == "/api/add-appointment") {
            Appointment apt;
            apt.id = "APT-" + to_string(db.getAppointmentCount() + 1);
            
            // Extract fields
            size_t pidPos = body.find("\"patientId\":\"");
            if (pidPos != string::npos) {
                pidPos += 13;
                apt.patientId = body.substr(pidPos, body.find("\"", pidPos) - pidPos);
            }
            
            size_t didPos = body.find("\"doctorId\":\"");
            if (didPos != string::npos) {
                didPos += 12;
                apt.doctorId = body.substr(didPos, body.find("\"", didPos) - didPos);
            }
            
            size_t datePos = body.find("\"date\":\"");
            if (datePos != string::npos) {
                datePos += 8;
                apt.date = body.substr(datePos, body.find("\"", datePos) - datePos);
            }
            
            size_t timePos = body.find("\"time\":\"");
            if (timePos != string::npos) {
                timePos += 8;
                apt.time = body.substr(timePos, body.find("\"", timePos) - timePos);
            }
            
            size_t descPos = body.find("\"description\":\"");
            if (descPos != string::npos) {
                descPos += 15;
                apt.description = body.substr(descPos, body.find("\"", descPos) - descPos);
            }
            
            apt.status = "Scheduled";
            db.addAppointment(apt);
            response << apt.toJSON();
        }
        else {
            response << "{\"error\":\"Endpoint not found\"}";
        }
        
        } catch (const exception& e) {
            response.str("");
            response << "{\"error\":\"" << e.what() << "\"}";
        } catch (...) {
            response.str("");
            response << "{\"error\":\"Unknown error occurred\"}";
        }
        
        string responseBody = response.str();
        stringstream httpResponse;
        httpResponse << "HTTP/1.1 200 OK\r\n"
                     << corsHeaders
                     << "Content-Type: application/json\r\n"
                     << "Content-Length: " << responseBody.length() << "\r\n"
                     << "\r\n"
                     << responseBody;
        
        return httpResponse.str();
    }
    
public:
    HTTPServer(HospitalDB& database, int serverPort = 8080) 
        : db(database), port(serverPort), serverSocket(INVALID_SOCKET) {}
    
    bool start() {
        #ifdef _WIN32
        WSADATA wsaData;
        if (WSAStartup(MAKEWORD(2, 2), &wsaData) != 0) {
            cerr << "WSAStartup failed" << endl;
            return false;
        }
        #endif
        
        serverSocket = socket(AF_INET, SOCK_STREAM, 0);
        if (serverSocket == INVALID_SOCKET) {
            cerr << "Socket creation failed" << endl;
            return false;
        }
        
        int opt = 1;
        setsockopt(serverSocket, SOL_SOCKET, SO_REUSEADDR, (char*)&opt, sizeof(opt));
        
        sockaddr_in serverAddr;
        serverAddr.sin_family = AF_INET;
        serverAddr.sin_addr.s_addr = INADDR_ANY;
        serverAddr.sin_port = htons(port);
        
        if (bind(serverSocket, (sockaddr*)&serverAddr, sizeof(serverAddr)) == SOCKET_ERROR) {
            cerr << "Bind failed" << endl;
            closesocket(serverSocket);
            return false;
        }
        
        if (listen(serverSocket, 10) == SOCKET_ERROR) {
            cerr << "Listen failed" << endl;
            closesocket(serverSocket);
            return false;
        }
        
        cout << "Server started on port " << port << endl;
        cout << "API endpoints available at http://localhost:" << port << "/api/*" << endl;
        
        while (true) {
            sockaddr_in clientAddr;
            socklen_t clientAddrLen = sizeof(clientAddr);
            SOCKET clientSocket = accept(serverSocket, (sockaddr*)&clientAddr, &clientAddrLen);
            
            if (clientSocket == INVALID_SOCKET) {
                continue;
            }
            
            handleClient(clientSocket);
        }
        
        return true;
    }
    
    ~HTTPServer() {
        if (serverSocket != INVALID_SOCKET) {
            closesocket(serverSocket);
        }
        #ifdef _WIN32
        WSACleanup();
        #endif
    }
};

int main(int argc, char* argv[]) {
    cout << "=== Hospital Management System - C++ Backend ===" << endl;
    
    // Determine data path
    string dataPath = argc > 1 ? argv[1] : "../../";
    
    // Initialize database
    HospitalDB db;
    
    // Load data
    loadAllData(db, dataPath);
    
    // Start HTTP server
    HTTPServer server(db, 8080);
    server.start();
    
    return 0;
}
