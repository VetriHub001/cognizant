package FileOperation;

import java.io.*;

// public class Main {

//     private static final String fileName = "privacy.txt";

//     public static void main(String[] args) {
//         File file = new File(fileName);
//         if (!file.exists()) {
//             try {
//                 if (file.createNewFile()) {  // Returns true if file was created
//                     System.out.println("File Created...");
//                     addContent();
//                     readContent();
//                 } else {
//                     System.out.println("Failed to create a file...");
//                 }
//             } catch (IOException e) {
//                 e.printStackTrace();
//             }
//         } else {
//             System.out.println("File Already Exists...");
//             readContent();
//         }
//     }

//     // Method to write text to a File 
//     public static void addContent() {
//         try (FileWriter writer = new FileWriter(fileName, true);
//              BufferedWriter bw = new BufferedWriter(writer)) {
//             bw.append("Samantha and Sairam are Together...");
//             bw.newLine();
//             bw.append("Sairam was Killed by wife...");
//             System.out.println("Content added to the file...");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }

//     // Method to read from a file
//     public static void readContent() {
//         try (FileReader fr = new FileReader(fileName);
//              BufferedReader br = new BufferedReader(fr)) {
//             String line;
//             while ((line = br.readLine()) != null) {
//                 System.out.println(line);
//             }
//             System.out.println("End of File...");
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }

// byts code
public class Main {

    private static final String fileName = "privacy.txt";

    // Method for creating a file
    public static void main(String[] args) {
        File file = new File(fileName);
        if(!file.exists()) {
            try{
                if(file.createNewFile())  //returns true if file was created
                {
                    System.out.println("File Created...");
                    addContent();
                    readContent();
                }
                else{
                    System.out.println("Failed to create a file...");
                }
            }catch(IOException e){
                e.printStackTrace();
            }
        }
        else{
            System.out.println("File Already Exits...");
        }

    }

    // Method to write text to a File 
    public static void addContent() throws IOException{
        FileWriter writer = null;
        BufferedWriter bw = null;
        try{
            writer = new FileWriter(fileName,true); 
            bw = new BufferedWriter(writer);
            bw.append("Samantha and Sairam is Togethor....");
            bw.newLine();
            bw.append("Sairam was Killed by wife....");
            writer.close();
            System.out.println("Content added  to the file...");
        }catch(IOException e){
           e.printStackTrace();
        }
    }

    // Method to read from a file
    public static void readContent(){
        try{
            FileReader fw = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fw);
            String line = null;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
            System.out.println("End of File...");
            br.close();
            fw.close();
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }


}

