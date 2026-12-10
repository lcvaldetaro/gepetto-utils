# Sets the minimum version of CMake required to build your native library.
# This ensures that a certain set of CMake features is available to
# your build.

cmake_minimum_required(VERSION 3.4.1)

set (base-dir ${PROJECT_SOURCE_DIR})
set (lib-files "/src/main/cpp/")
set (c-files "src/main/cpp/")

#include directories
include_directories(${c-files})

#dynamic libraries to be used
find_library( log-lib log )
find_library( m-lib m )
find_library( z-lib z )

SET (CMAKE_C_FLAGS  "${CMAKE_C_FLAGS}  -DNO_SSL -DNO_CRYPT -DLINUX -DANDROID -DANDROID_STUDIO -DSHARED_LIBRARY -falign-functions=16 -Wno-implicit-function-declaration -Wno-implicit-int -Wno-return-type -Wno-pointer-sign -Wno-empty-body -Wno-comment -Wtautological-constant-out-of-range-compare " )
SET (CMAKE_C_FLAGS  "${CMAKE_C_FLAGS} ${GCC_COMPILATION_FLAGS}" )

include_directories(${c-files}${dir-mpg})

if (CMAKE_SYSTEM_PROCESSOR STREQUAL "armv7-a")
    SET (CMAKE_C_FLAGS  " -DBITS32 -DARM ${CMAKE_C_FLAGS}" )
elseif (CMAKE_SYSTEM_PROCESSOR STREQUAL "aarch64")
    SET (CMAKE_C_FLAGS  " -DBITS64 -DARM ${CMAKE_C_FLAGS}" )
elseif (CMAKE_SYSTEM_PROCESSOR STREQUAL "i686")
    SET (CMAKE_C_FLAGS  " -DBITS32 -DINTEL ${CMAKE_C_FLAGS}" )
else()
    SET (CMAKE_C_FLAGS  " -DBITS64 -DINTEL ${CMAKE_C_FLAGS}" )
endif()

set (lib-adv "gccutils")
set (dir-adv "/")

add_library( ${lib-adv}
        SHARED
        ${c-files}${dir-adv}/gccutils.c
)

target_link_libraries(${lib-adv} ${log-lib} )
target_link_libraries(${lib-adv} ${m-lib} )
target_link_options(${lib-adv} PRIVATE "-Wl,-z,max-page-size=16384")
