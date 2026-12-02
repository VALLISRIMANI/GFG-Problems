/* Class structure for Student
class Student {
    public int id;
    public String name;
    public Student bestFriend;

    public Student(int id, String name);
    public void setBestFriend(Student friendStudent);
    public void changeBestFriend(Student newFriend);
    public Student getBestFriend();
}
*/

class Student {
    public int id;
    public String name;
    public Student bestFriend;

    // Constructor to initialize student details
    public Student(int id, String name) {
        // code here
        this.id = id;
        this.name = name;
    }

    // Function to set the initial best friend
    public void setBestFriend(Student friendStudent) {
        // code here
        this.bestFriend = friendStudent;
    }

    // Function to update the best friend
    public void changeBestFriend(Student newFriend) {
        // code here
        this.bestFriend = newFriend;
    }

    // Function to return reference to the best friend
    public Student getBestFriend() {
        // code here
        return this.bestFriend;
    }
}