package TheoryClass.OOPS.Inheritance.Example1;
/*
24/07/2025
 */
public class Encapsulation {

        private String name;      //Global variable
        private int age;
        private int rollNo;
        public long phoneNumber;
        public Encapsulation(String name,int age,int rollNo){   //Local variable
            this.name=name;
            this.age=age;
            this.rollNo=rollNo;
        }

        //Getter method
        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public int getRollNo() {
            return rollNo;
        }

        //Setter method
        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setRollNo(int rollNo) {
            this.rollNo = rollNo;
        }

        public void display(){
            System.out.println();
        }
    }

