

public class main
{
    static boolean check = true;
    public static void main(String[] args)
    {
        int count = UtilityBelt.readInt("How many people do you want to track? :", 0,5);
                                        //must solve issue for 0 cases on top and bottom lines
        int count2 = UtilityBelt.readInt("How many exercises do you want to track? : ", 0, 5);

        String[] exercisesWeight = new String[count2];
        String[] exercises = new String[count2];
        Person[] People = new Person[count];

        exercises[0] = UtilityBelt.readString("Enter the exercises you would like to track (Will Be Tracked In In lbs):");
        for(int i = 1; i < exercises.length; i++) {
            exercises[i] = UtilityBelt.readString(":");
        }

        for(int i = 1 ; i < count2 ; i++){
            People[i] = (new Person(
                    UtilityBelt.readString("Name :"), UtilityBelt.readInt("Age :",0, 110), UtilityBelt.readChar("Sex :", "MmFf"), exercises, exercisesWeight)
            );
        }

        System.out.println("Before" + People[0]);
        exercisesWeight[0] = "EMPTY";
        System.out.println("After" + People[0]);


        //System.out.printf("[0] ~ %s%n[1] ~ %s%n[2] ~ %s%n[3] ~ %s%n", exercises[0], exercises[1], exercises[2], exercises[3]);

        for(int i = 0 ; i < exercises.length ; i++){
            System.out.printf("[%d] ~ %s%n", i, exercises[i]);
        }

        do {
            accessArray(UtilityBelt.readInt("What exercise would you like to edit? :", 0, 3),  exercisesWeight);
        }
        while(check);

        System.out.printf("Here are you current stats :%n&n");
        printStringArray(exercisesWeight, exercises);
        System.out.println("\nHave A Great Recovery 💪🏾");
    }

    /**
     * changes value of the index chosen by user, adding 'lbs' to the end of value. Prompts user to continue running program
     *
     * @param choice integer value represents users choice of exercise
     * @param array String[] value passes allExercises array
     *
     */
    public static void accessArray(int choice, String[] array){
        array[choice] = ((String.valueOf(UtilityBelt.readInt("Input Data :", 0, 500))) + " lbs");
        //System.out.println("["+choice+"] "+array[choice]);
        if(UtilityBelt.readChar("Would you like to continue adding data? [Y] [N]:", "YN") == 'N') {
            check = false;
        }
    }

    /**
     * changes value of the index chosen by user, adding 'lbs' to the end of value. Prompts user to continue running program
     *
     * @param array String[] holds values of each excersise
     * @param other String[] holds names of each exercise
     *
     */
    public static void printStringArray(String[] array, String[] other){
        for(int i = 0; i < array.length; i++){
            System.out.printf("[%s] ~ %s\n", other[i], array[i]);
        }
    }
}