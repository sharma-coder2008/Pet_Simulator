import java.util.Scanner;

public class Pet_Simulator
{
    public static void main(String args[])
    {
        int energy, hunger, fun;
        energy = 10;
        hunger = 10;
        fun = 10;

        char action = 'z';
        char ch = 'Y';
        String pname = "";

        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your name😊😊 : ");
        String name = sc.nextLine();

        System.out.println("Enter your pet's name😊😊 : ");
        pname = sc.nextLine();

        System.out.println("Do you have a dog🐶🐶 or a cat🐱🐱?");
        System.out.println("Enter 'D' for dog🐶🐶 and Enter 'C' for cat🐱🐱");
        char pet = sc.next().charAt(0);

        if(pet == 'D' || pet == 'd')
        {
            System.out.println(" ");
            System.out.println("🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶🐶");
            System.out.println("🐶🐶🐶🐶🐶🐶🐶🐶DOGGYYYYYYYYY🐶🐶🐶🐶🐶🐶🐶");
            System.out.println(" ");

            System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
            System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
            System.out.println(" ");
            while(ch == 'Y' || ch == 'y')
            {
                System.out.println("Hunger😋 : "+hunger);
                System.out.println("Energy🔋 : "+energy);
                System.out.println("Fun😜 : "+fun);
                
                System.out.println("What will you like to do now?");
                System.out.println("Enter 'E' to eat food🍔🍔");
                System.out.println("Enter 'P' to play🛝🛝");
                System.out.println("Enter 'W' to walk🐕🐕");

                action = sc.next().charAt(0);

                if(action == 'E' || action == 'e')
                {
                    if(hunger == 10)
                    {
                        System.out.println(pname+" is already full!!!✌🏼✌🏼✌🏼");
                    }
                    else
                    {
                        hunger += 1;
                        System.out.println("Hunger😋 : "+hunger);
                    }

                    if(energy == 10)
                    {
                        System.out.println(pname+" is already fully energetic!!!✌🏼✌🏼✌🏼");
                    }
                    else
                    {
                        energy += 1;
                        System.out.println("Energy🔋 : "+energy);
                    }

                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                if(action == 'P' || action == 'p')
                {
                    if(hunger > 3)
                    {
                        hunger = Math.max(0, hunger - 3);
                        System.out.println("Hunger😋 : "+hunger);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+" is hungryyy!!!😵😵😵");
                    }

                    if(energy > 2)
                    {
                        energy = Math.max(0, energy - 2);
                        System.out.println("Energy🔋 : "+energy);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+"'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                    }
                    
                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                if(action == 'W' || action == 'w')
                {
                    if(hunger > 2)
                    {
                        hunger = Math.max(0, hunger - 2);
                        System.out.println("Hunger😋 : "+hunger);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+" is hungryyy!!!😵😵😵");
                    }

                    if(energy > 1)
                    {
                        energy -= 1;
                        System.out.println("Energy🔋 : "+energy);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+"'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                    }
                    
                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                System.out.println("Would you like to perform a new action?");
                System.out.println("Enter 'Y' for yes");
                System.out.println("Enter to 'N' for no");

                ch = sc.next().charAt(0);
            }

            System.out.println("Thank you !!!!");
        }



        else
        {
            System.out.println(" ");
            System.out.println("🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱🐱");
            System.out.println("🐱🐱🐱🐱🐱🐱🐱KITTYYYYYYYYYYY🐱🐱🐱🐱🐱🐱🐱");
            System.out.println(" ");

            System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
            System.out.println("🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷🌷");
            System.out.println(" ");
            while(ch == 'Y' || ch == 'y')
            {
                System.out.println("Hunger😋 : "+hunger);
                System.out.println("Energy🔋 : "+energy);
                System.out.println("Fun😜 : "+fun);
                
                System.out.println("What will you like to do now?");
                System.out.println("Enter 'E' to eat food🍔🍔");
                System.out.println("Enter 'P' to play🛝🛝");
                System.out.println("Enter 'W' to walk🐕🐕");

                action = sc.next().charAt(0);

                if(action == 'E' || action == 'e')
                {
                    if(hunger == 10)
                    {
                        System.out.println(pname+" is already full!!!✌🏼✌🏼✌🏼");
                    }
                    else
                    {
                        hunger += 1;
                        System.out.println("Hunger😋 : "+hunger);
                    }

                    if(energy == 10)
                    {
                        System.out.println(pname+" is already fully energetic!!!✌🏼✌🏼✌🏼");
                    }
                    else
                    {
                        energy += 1;
                        System.out.println("Energy🔋 : "+energy);
                    }

                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                if(action == 'P' || action == 'p')
                {
                    if(hunger > 3)
                    {
                        hunger = Math.max(0, hunger - 3);
                        System.out.println("Hunger😋 : "+hunger);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+" is hungryyy!!!😵😵😵");
                    }

                    if(energy > 2)
                    {
                        energy = Math.max(0, energy - 2);
                        System.out.println("Energy🔋 : "+energy);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+"'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                    }
                    
                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                if(action == 'W' || action == 'w')
                {
                    if(hunger > 2)
                    {
                        hunger = Math.max(0, hunger - 2);
                        System.out.println("Hunger😋 : "+hunger);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+" is hungryyy!!!😵😵😵");
                    }

                    if(energy > 1)
                    {
                        energy -= 1;
                        System.out.println("Energy🔋 : "+energy);
                    }
                    else
                    {
                        System.out.println("Oh no!! "+pname+"'s energy is low, feed him, hungryyy!!!🪫🪫🪫");
                    }
                    
                    if(fun<10)
                    {
                        fun += 1;
                        System.out.println("Fun😜 : "+fun);
                    }
                    else
                    {
                        fun = 10;
                        System.out.println("Fun😜 : "+fun);
                    }
                }

                System.out.println("Would you like to perform a new action?");
                System.out.println("Enter 'Y' for yes");
                System.out.println("Enter to 'N' for no");

                ch = sc.next().charAt(0);
            }

            System.out.println("Thank you !!!!");
        }
    }
}