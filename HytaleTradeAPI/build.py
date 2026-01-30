import os
import zipfile

def compile_and_package():
    print("1. Compiling Java files...")
    
    # Create build directory
    os.makedirs("target/classes", exist_ok=True)
    
    # Compile (basit bir API, dependency yok)
    source_dir = "src/main/java/com/sabo/hytaletrade/api/economy"
    output_dir = "target/classes"
    
    java_files = [
        "src/main/java/com/sabo/hytaletrade/api/economy/EconomyProvider.java",
        "src/main/java/com/sabo/hytaletrade/api/economy/EconomyBridge.java"
    ]
    
    compile_cmd = f'javac -d {output_dir} {" ".join(java_files)}'
    result = os.system(compile_cmd)
    
    if result != 0:
        print("❌ Compilation failed!")
        return False
    
    print("✅ Compilation successful!")
    print("2. Creating JAR...")
    
    # Create JAR
    jar_path = "target/HytaleTradeAPI-1.0.0.jar"
    with zipfile.ZipFile(jar_path, 'w', zipfile.ZIP_DEFLATED) as jar:
        # Add compiled classes
        for root, dirs, files in os.walk(output_dir):
            for file in files:
                file_path = os.path.join(root, file)
                arcname = os.path.relpath(file_path, output_dir)
                jar.write(file_path, arcname)
    
    print(f"✅ JAR created: {jar_path}")
    return True

if __name__ == "__main__":
    compile_and_package()
