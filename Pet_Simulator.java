import java.util.Scanner;

public class Pet_Simulator
{
    public static void main(String args[])
    {
        // declaring and initializing required variables
        int energy, hunger, fun;
        energy = 10;
        hunger = 10;
        fun = 10;
        char action = 'z';
        char ch = 'Y';
        String pname = "";
        char ch_p = 'Y';

        // Initializing Scanner class
        Scanner sc = new Scanner(System.in);

        // Inputting the name of user's name
        System.out.println("Enter your name😊😊 : ");
        String name = sc.nextLine();

        // Inputting user's pet's name
        System.out.println("Enter your pet's name😊😊 : ");
        pname = sc.nextLine();

        // Inputting whether user has a dog or cat
        System.out.println("Do you have a dog🐶🐶 or a cat🐱🐱?");
        System.out.println("Enter 'D' for dog🐶🐶 and Enter 'C' for cat🐱🐱");
        
        char pet = Character.toUpperCase(sc.next().charAt(0));

        while (ch_p == 'Y')
        {
            switch (pet)
            {
                // Block of commands if user has a dog
                case 'D':
                    System.out.println(" ");
                    System.out.println("🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶");
                    System.out.println("🐶🐶🐶🐶🐶🐶🐶🐶DOGGYYYYYYY🐶🐶🐶🐶🐶🐶");
                    System.out.println(" ");

                    System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
                    System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
                    System.out.println(" ");

                    // Block of commands for actions on dog
                    while (ch == 'Y')
                    {
                        System.out.println("Hunger😋 : " + hunger);
                        System.out.println("Energy🔋 : " + energy);
                        System.out.println("Fun😜 : " + fun);

                        System.out.println("What will you like to do now?");
                        System.out.println("Enter 'E' to eat food🍔🍔");
                        System.out.println("Enter 'P' to play🛝🛝");
                        System.out.println("Enter 'W' to walk🐕🐕");

                        action = Character.toUpperCase(sc.next().charAt(0));

                        // Changing the parameters as per the action
                        switch (action)
                        {
                            // If action is 'EAT'
                            case 'E':
                                if (hunger == 10)
                                {
                                    System.out.println(pname + " is already full!!!✌🏼✌🏼✌🏼");
                                }
                                else
                                {
                                    hunger += 1;
                                    System.out.println("Hunger😋 : " + hunger);
                                }

                                if (energy == 10)
                                {
                                    System.out.println(pname + " is already fully energetic!!!✌🏼✌🏼✌🏼");
                                }
                                else
                                {
                                    energy += 1;
                                    System.out.println("Energy🔋 : " + energy);
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // If action is 'PLAY'
                            case 'P':
                                if (hunger > 3)
                                {
                                    hunger = Math.max(0, hunger - 3);
                                    System.out.println("Hunger😋 : " + hunger);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + " is hungryyy!!!😵😵😵");
                                }

                                if (energy > 2)
                                {
                                    energy = Math.max(0, energy - 2);
                                    System.out.println("Energy🔋 : " + energy);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + "'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // If action is 'WALK'
                            case 'W':
                                if (hunger > 2)
                                {
                                    hunger = Math.max(0, hunger - 2);
                                    System.out.println("Hunger😋 : " + hunger);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + " is hungryyy!!!😵😵😵");
                                }

                                if (energy > 1)
                                {
                                    energy -= 1;
                                    System.out.println("Energy🔋 : " + energy);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + "'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // default case for invalid input
                            default:
                                System.out.println("Invalid Choice!!!!❌❌❌");
                                break;
                        }

                        // Asking the user whether he wants to perform another action
                        System.out.println("Would you like to perform a new action?");
                        System.out.println("Enter 'Y' for yes");
                        System.out.println("Enter 'N' for no");

                        ch = Character.toUpperCase(sc.next().charAt(0));
                    }

                    System.out.println("Thank you !!!!");

                    break;

                // Block of commands if user has a cat
                case 'C':
                    System.out.println(" ");
                    System.out.println("🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱");
                    System.out.println("🐱🐱🐱🐱🐱🐱🐱KITTYYYYYYYYYYY🐱🐱🐱🐱🐱🐱🐱");
                    System.out.println(" ");

                    System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
                    System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
                    System.out.println(" ");

                    // Block of commands for actions on cat
                    while (ch == 'Y')
                    {
                        System.out.println("Hunger😋 : " + hunger);
                        System.out.println("Energy🔋 : " + energy);
                        System.out.println("Fun😜 : " + fun);

                        System.out.println("What will you like to do now?");
                        System.out.println("Enter 'E' to eat food🍔🍔");
                        System.out.println("Enter 'P' to play🛝🛝");
                        System.out.println("Enter 'W' to walk🐈🐈");

                        action = Character.toUpperCase(sc.next().charAt(0));

                        // Changing the parameters as per the action
                        switch (action)
                        {
                            // If the action is EAT
                            case 'E':
                                if (hunger == 10)
                                {
                                    System.out.println(pname + " is already full!!!✌🏼✌🏼✌🏼");
                                }
                                else
                                {
                                    hunger += 1;
                                    System.out.println("Hunger😋 : " + hunger);
                                }

                                if (energy == 10)
                                {
                                    System.out.println(pname + " is already fully energetic!!!✌🏼✌🏼✌🏼");
                                }
                                else
                                {
                                    energy += 1;
                                    System.out.println("Energy🔋 : " + energy);
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // If the action is PLAY
                            case 'P':
                                if (hunger > 3)
                                {
                                    hunger = Math.max(0, hunger - 3);
                                    System.out.println("Hunger😋 : " + hunger);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + " is hungryyy!!!😵😵😵");
                                }

                                if (energy > 2)
                                {
                                    energy = Math.max(0, energy - 2);
                                    System.out.println("Energy🔋 : " + energy);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + "'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // If the action is WALK
                            case 'W':
                                if (hunger > 2)
                                {
                                    hunger = Math.max(0, hunger - 2);
                                    System.out.println("Hunger😋 : " + hunger);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + " is hungryyy!!!😵😵😵");
                                }

                                if (energy > 1)
                                {
                                    energy -= 1;
                                    System.out.println("Energy🔋 : " + energy);
                                }
                                else
                                {
                                    System.out.println("Oh no!! " + pname + "'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                                }

                                if (fun < 10)
                                {
                                    fun += 1;
                                    System.out.println("Fun😜 : " + fun);
                                }
                                else
                                {
                                    fun = 10;
                                    System.out.println("Fun😜 : " + fun);
                                }

                                break;

                            // default case for invalid input
                            default:
                                System.out.println("Invalid Choice!!!!❌❌❌");
                                break;
                        }

                        // Asking the user whether he wants to perform another action
                        System.out.println("Would you like to perform a new action?");
                        System.out.println("Enter 'Y' for yes");
                        System.out.println("Enter 'N' for no");

                        ch = Character.toUpperCase(sc.next().charAt(0));
                    }

                    System.out.println("Thank you !!!!");

                    break;

                // default case for invalid pet choice
                default:
                    System.out.println("Invalid Choice!!!!❌❌❌");
                    System.out.println("Would you like to try again?");
                    System.out.println("Enter 'Y' for yes");
                    System.out.println("Enter 'N' for no");

                    ch_p = Character.toUpperCase(sc.next().charAt(0));

                    if (ch_p == 'Y')
                    {
                        System.out.println("Do you have a dog🐶🐶 or a cat🐱🐱?");
                        pet = Character.toUpperCase(sc.next().charAt(0));
                    }
                    break;
            }
        }

        System.out.println("Thank you !!!!");
    }
}
