package limbus;
import java.util.*;

public class limbus3 
{

// Unit Data
    // Stats (Both Mutable) (Min,Max)
        // Health (0,200)
        // Sanity (-45,45)
    // Skills
        // Base Power
        // Coin Power
        // # of Coins

// Skill Formula
    // Initialize the existing finalPower
    // For every coin in the skill:
        // Generate a number from 1-100
        // 
    // Sample Code
        // int finalPower = basePower
        // while (int i=0; i<=coinNum; i++)
            // int Coinflip = (Math.random()*99+1);
            // if (Coinflip + Sanity >= 51) {
                // finalPower += coinPower
            // }


//[---------------------------------------------------------------------------------]//

// Unit Library

    // Unit One
    ArrayList<Integer> unitStats1 = new ArrayList<>(List.of(
        200, 0
    ));

    ArrayList<Integer> skillOne1 = new ArrayList<>(List.of(
    3, 4, 2 // Final Power = 11
    ));

    ArrayList<Integer> skillTwo1 = new ArrayList<>(List.of(
    6, 7, 1 // Final Power = 13
    ));

    ArrayList<Integer> skillThree1 = new ArrayList<>(List.of(
    6, 3, 3 // Final Power = 15
    ));

    ArrayList<ArrayList> Brawler = new ArrayList<>(List.of(
        unitStats1,
        skillOne1,
        skillTwo1,
        skillThree1
    ));


    // Unit Two
    ArrayList<Integer> unitStats2 = new ArrayList<>(List.of(
        235, 0
    ));

    ArrayList<Integer> skillOne2 = new ArrayList<>(List.of(
    6, 4, 1 // Final Power = 10
    ));

    ArrayList<Integer> skillTwo2 = new ArrayList<>(List.of(
    7, 3, 2 // Final Power = 13
    ));

    ArrayList<Integer> skillThree2 = new ArrayList<>(List.of(
    0, 4, 4 // Final Power = 16
    ));

    ArrayList<ArrayList> Swordsman = new ArrayList<>(List.of(
        unitStats2,
        skillOne2,
        skillTwo2,
        skillThree2
    ));


    // Unit Lib
    ArrayList<ArrayList> unitLib = new ArrayList<>(List.of(
        Brawler,
        Swordsman
    ));
    


//[---------------------------------------------------------------------------------]//

// Character Selection
public static String characterSelect() {

    for (unit : unitLib) {
        system.out.println(unit)
    }
}


































/*System.out.println("Pick Character to edit Ally/Nemesis: ")
String Option1 = sc.nextLine;
while Option1 != Ready
{
    if Option1 == Ally
    {
        System.out.println("Enter HP: ")
        System.out.println("Enter SP: ")
        System.out.println("Enter S1: ")
        System.out.println("Enter S2: ")
        System.out.println("Enter S3: ")
    }
    if Option1 == Enemy
    {
        System.out.println("Enter HP: ")
        System.out.println("Enter SP: ")
        System.out.println("Enter S1: ")
        System.out.println("Enter S2: ")
        System.out.println("Enter S3: ")
    }
}
attacks loops for each coin in skill = math.random(1-100) + characterSanity(-45 to 45)
if x>= 51 (good bonus go to next coin) else (bad no bonus go to next coin)
until no coins left (they stack on base attack power)
*/