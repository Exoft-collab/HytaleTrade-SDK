import zipfile
import os
import shutil

def build_bridge():
    build_dir = "build_temp"
    if os.path.exists(build_dir):
        shutil.rmtree(build_dir)
    os.makedirs(build_dir)
    
    print("1. Compiling Java files...")
    
    # HytaleServer.jar path
    server_jar = "../HytaleServer.jar"
    api_jar = "../HytaleTradeAPI/target/HytaleTradeAPI-1.0.0.jar"
    
    # Compile
    source_file = "src/main/java/com/example/economybridge/ExampleEconomyBridgePlugin.java"
    output_dir = "build_temp"
    
    compile_cmd = f'javac -cp "{server_jar};{api_jar}" -d {output_dir} {source_file}'
    result = os.system(compile_cmd)
    
    if result != 0:
        print("❌ Compilation failed!")
        return False
    
    print("✅ Compilation successful!")
    print("2. Creating JAR...")
    
    # Copy manifest
    shutil.copy("src/main/resources/manifest.json", os.path.join(build_dir, "manifest.json"))
    
    # Create JAR
    output_jar = "ExampleEconomyBridge.jar"
    with zipfile.ZipFile(output_jar, 'w', zipfile.ZIP_DEFLATED) as zipf:
        for root, dirs, files in os.walk(build_dir):
            for file in files:
                file_path = os.path.join(root, file)
                arcname = os.path.relpath(file_path, build_dir)
                zipf.write(file_path, arcname)
    
    print(f"✅ JAR created: {output_jar}")
    
    # Cleanup
    shutil.rmtree(build_dir)
    return True

if __name__ == "__main__":
    build_bridge()
