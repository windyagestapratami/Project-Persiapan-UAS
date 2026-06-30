package model;

public class Lecturer extends Person {
   private String nidn;
   private String expertise;

   public Lecturer(String idCard, String name, String nidn, String expertise) {
      super(idCard, name);
      this.nidn = nidn;
      this.expertise = expertise;
   }

   public String getName() {
      return this.name;
   }

   public String getNidn() {
      return this.nidn;
   }

   public void setNidn(String nidn) {
      this.nidn = nidn;
   }

   public String getExpertise() {
      return this.expertise;
   }

   public void setExpertise(String expertise) {
      this.expertise = expertise;
   }

   public String toString() {
      return this.name;
   }
}
