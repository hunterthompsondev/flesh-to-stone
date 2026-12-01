# Flesh to Stone #
Text based adventure game based on escaping a troll den.

## Getting started ##
You can either download the executable for your given operating system directly or view steps on how to build the application from source.

## Downloads ##
NOTE: Linux, and Mac downloads must be unzipped first.
| Platform | Link |
| :--- | :--- |
| Linux | [fleshtostone-linux-x64.tar.gz](https://github.com/hunterthompsondev/flesh-to-stone/releases/latest/download/fleshtostone-linux-x64.tar.gz) |
| Windows | [fleshtostone-windows-x64.exe](https://github.com/hunterthompsondev/flesh-to-stone/releases/latest/download/fleshtostone-windows-x64.exe) |
| MacOS | [fleshtostone-macos-arm64.tar.gz](https://github.com/hunterthompsondev/flesh-to-stone/releases/latest/download/fleshtostone-macos-arm64.tar.gz) |
| MacOS (intel) | [fleshtostone-macos-x64.tar.gz](https://github.com/hunterthompsondev/flesh-to-stone/releases/latest/download/fleshtostone-macos-x64.tar.gz) |


## Building from source ##
There are two options when building from source. You can build the application into a jar file or an executable binary.

### Building jar ###
#### Requirements ####
- git
- JDK 21 or newer
- Maven 3.10 or newer

#### Steps ####
1. Clone and enter the repository `git clone https://github.com/hunterthompsondev/flesh-to-stone.git && cd flesh-to-stone`
2. Build the jar by running `mvn clean package -DskipTests`. The file will be output in `/target`
3. Finally, run the jar using `java -jar <path-to-jar>`

### Building binary ###
#### Requirements ####
- git
- GraalVM JDK 21 or newer
- Maven 3.10 or newer

#### Steps ####
1. Clone the repository `git clone https://github.com/hunterthompsondev/flesh-to-stone.git && cd flesh-to-stone`
2. Build the binary by running `mvn -Pnative clean package -DskipTests`. The file will be output in `/target`
3. Finally, run the executable
