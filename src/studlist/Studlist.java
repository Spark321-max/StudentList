/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package studlist;

/**
 *
 * @author Matthew Sanderson, 2026
 */
public class Studlist {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Student[] students = new Student[5];
        students[0] = new Student();
        students[0].setName("Alice");
        students[0].setId(10);

        students[1] = new Student();
        students[1].setName("Brandon");
        students[1].setId(11);

        students[2] = new Student();
        students[2].setName("Carlos");
        students[2].setId(12);

        students[3] = new Student();
        students[3].setName("Diana");
        students[3].setId(13);

        students[4] = new Student();
        students[4].setName("Emily");
        students[4].setId(14);
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].getId() + " " + students[i].getName());
        }


    }

}
