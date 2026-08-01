package dao;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import adt.LinkedQueue;
import adt.QueueInterface;
import entity.Housekeeping;

public class HousekeepingDAO {
  private String fileName = "housekeeping.dat";
  
  public void saveCleaningToFile(QueueInterface<Housekeeping> cleaningQueue) {
    File file = new File(fileName);
    try {
      ObjectOutputStream ooStream = new ObjectOutputStream(new FileOutputStream(file));
      ooStream.writeObject(cleaningQueue);
      ooStream.close();
    } catch (FileNotFoundException ex) {
      System.out.println("\nFile not found");
    } catch (IOException ex) {
      System.out.println("\nCannot save to file");
    }
  }

  public QueueInterface<Housekeeping> retrieveFromFile() {
    File file = new File(fileName);
    QueueInterface<Housekeeping> queue = new LinkedQueue<>();
    try {
      ObjectInputStream oiStream = new ObjectInputStream(new FileInputStream(file));
      queue = (QueueInterface<Housekeeping>) oiStream.readObject();
      oiStream.close();
    } catch (FileNotFoundException ex) {
      System.out.println("\nNo such file.");
    } catch (IOException ex) {
      System.out.println("\nCannot read from file.");
    } catch (ClassNotFoundException ex) {
      System.out.println("\nClass not found.");
    }
      return queue;
  }
}