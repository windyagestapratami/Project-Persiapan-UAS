package model;

import java.util.ArrayList;

public class Student extends Person {
   private String nim;
   private String StudiProgram;
   private ArrayList<KRS> krslist;

   public Student(String IdCard, String name, String nim, String StudiProgram) {
      super(IdCard, name);
      this.nim = nim;
      this.StudiProgram = StudiProgram;
      this.krslist = new ArrayList();
   }

   public String toString() {
      return this.name;
   }

   public String getNim() {
      return this.nim;
   }

   public String getStudiProgram() {
      return this.StudiProgram;
   }

   public void addKRS(KRS krs) {
      this.krslist.add(krs);
   }
}
