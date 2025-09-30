import java.io.*;

public class MyClassLoader extends ClassLoader {
    @Override
    public Class<?> loadClass(String name) throws ClassNotFoundException {
        // Let system classes load normally
        if (!"MyClass".equals(name)) {
            return super.loadClass(name);
        }

        try {
            // Read the .class file manually
            String fileName = name + ".class";
            InputStream input = new FileInputStream(fileName);
            byte[] buffer = input.readAllBytes();
            input.close();

            // Define a new class with a new loader
            return defineClass(name, buffer, 0, buffer.length);
        } catch (IOException e) {
            throw new ClassNotFoundException(name, e);
        }
    }
}
