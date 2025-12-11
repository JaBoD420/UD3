public class Person {

    private String name;
    private int age;
    private char sex;
    private String[] exerciseName;
    private String[] exerciseWeight;

    public Person() {
        this.name = "Unknown";
        this.age = 0;
        this.sex = 'X';
    }

    public Person(String name, int age, char sex, String[] exerciseName, String[] exerciseWeight) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.exerciseName = exerciseName;
        this.exerciseWeight = exerciseWeight;
    }

    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
        this.sex = other.sex;
    }

    //Accessors
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSex() {
        return sex;
    }

    public String[] getExerciseName() {
        String[] ret = new String [this.exerciseName.length];
        for(int i = 0; i < this.exerciseName.length; i++){
            ret[i] = this.exerciseName[i];
        }
        return ret;
    }
    public String[] getExerciseWeight() {
        String[] ret = new String [this.exerciseWeight.length];
        for(int i = 0; i < this.exerciseWeight.length; i++){
            ret[i] = this.exerciseWeight[i];
        }
        return ret;
    }

    //Mutators
    public void setAll(String name, int age, char sex, String[] exerciseName, String[] exerciseWeight) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.exerciseName = exerciseName;
        this.exerciseWeight = exerciseWeight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void setSex(char sex) {
        this.sex = sex;
    }
}
