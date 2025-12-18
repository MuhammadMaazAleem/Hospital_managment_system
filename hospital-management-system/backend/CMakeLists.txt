cmake_minimum_required(VERSION 3.10)
project(HospitalManagementSystem)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

# Add include directory
include_directories(include)

# Source files
set(SOURCES
    src/main.cpp
    src/DataLoader.cpp
)

# Create executable
add_executable(hospital_server ${SOURCES})

# Platform-specific libraries
if(WIN32)
    target_link_libraries(hospital_server ws2_32)
else()
    target_link_libraries(hospital_server pthread)
endif()

# Output directory
set_target_properties(hospital_server PROPERTIES
    RUNTIME_OUTPUT_DIRECTORY "${CMAKE_BINARY_DIR}/bin"
)

message(STATUS "Configured Hospital Management System Backend")
message(STATUS "Build type: ${CMAKE_BUILD_TYPE}")
