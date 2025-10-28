import java.io.*;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class GameSaver {

    public static void main(String[] args) {
        String savePath = "C:\\Users\\serafishko.andrei\\SaveGame";

        GameProgress save1 = new GameProgress(100, 5, 10, 150.5);
        GameProgress save2 = new GameProgress(80, 3, 7, 95.2);
        GameProgress save3 = new GameProgress(50, 1, 3, 30.0);

        // Сохранение в файлы:
        saveGame(savePath + "\\save1.dat", save1);
        saveGame(savePath + "\\save2.dat", save2);
        saveGame(savePath + "\\save3.dat", save3);

        // Пути к файлам:
        List<String> filesToZip = Arrays.asList(
                savePath + "\\save1.dat",
                savePath + "\\save2.dat",
                savePath + "\\save3.dat"
        );

        // Архив:
        zipFiles(savePath + "\\saves.zip", filesToZip);

        // Удаляем исходники:
        for (String filePath : filesToZip) {
            File file = new File(filePath);
            if (file.exists()) {
                boolean deleted = file.delete();
                System.out.println("Файл " + filePath + " удалён: " + deleted);
            }
        }

        System.out.println("Задача 2 выполнена: сохранения созданы, заархивированы и исходники удалены.");
    }


    public static void saveGame(String filePath, GameProgress gameProgress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gameProgress);
            System.out.println("Сохранение записано: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    public static void zipFiles(String zipPath, List<String> filePaths) {
        try (FileOutputStream fos = new FileOutputStream(zipPath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            for (String filePath : filePaths) {
                File file = new File(filePath);
                if (!file.exists()) continue;

                String fileName = file.getName();

                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry zipEntry = new ZipEntry(fileName);
                    zos.putNextEntry(zipEntry);

                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }

                    zos.closeEntry();
                    System.out.println("Добавлен в архив: " + fileName);
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка при создании архива: " + e.getMessage());
        }
    }
}