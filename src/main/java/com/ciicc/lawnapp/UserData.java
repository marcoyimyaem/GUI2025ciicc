package com.ciicc.lawnapp;

import com.ciicc.lawnapp.Users;

import java.util.ArrayList;
import java.util.List;

public class UserData {
    static List<Users> Userss = new ArrayList<>();
    public static void addUserss(Users user){
        Userss.add(user);
    }
    public static List<Users> getUserss() {


        Userss.add(new Users(1, "Julia", "Joinsey", "9077205603", "4083"));
        Userss.add(new Users(2, "Valma", "Sutty", "9539809908", "3512"));
        Userss.add(new Users(3, "Monique", "Olding", "9588370511", "4050"));
        Userss.add(new Users(4, "Clementina", "Shall", "9233562111", "9845"));
        Userss.add(new Users(5, "Hans", "Licciardello", "9513551806", "7197"));
        Userss.add(new Users(6, "Aundrea", "Britnell", "9282962610", "7307"));
        Userss.add(new Users(7, "Lane", "Ebhardt", "9030003505", "8204"));
        Userss.add(new Users(8, "Mira", "McIllrick", "9072146611", "4609"));
        Userss.add(new Users(9, "Reade", "Lidgate", "9651250418", "1286"));
        Userss.add(new Users(10, "Margie", "Aldin", "9781439829", "8702"));
        Userss.add(new Users(11, "Sabrina", "Gheraldi", "9843409491", "2790"));
        Userss.add(new Users(12, "Robinett", "Gunter", "9858209379", "7774"));
        Userss.add(new Users(13, "Alvis", "Tether", "9245598098", "8480"));
        Userss.add(new Users(14, "Giffie", "Meads", "9304583602", "5144"));
        Userss.add(new Users(15, "Lorne", "Shiell", "9451354879", "9229"));
        Userss.add(new Users(16, "Lenci", "Fido", "9362671591", "3339"));
        Userss.add(new Users(17, "Mavra", "Slym", "9997504087", "2115"));
        Userss.add(new Users(18, "Berkeley", "Flello", "9365327466", "9953"));
        Userss.add(new Users(19, "Allin", "Cordeau", "9120487327", "7597")); // removed stray ']'
        Userss.add(new Users(20, "Devin", "Tape", "9114224249", "8144"));
        Userss.add(new Users(21, "Ashla", "Rollingson", "9556727519", "2192"));
        Userss.add(new Users(22, "Alaine", "McMichan", "9029853348", "8892"));
        Userss.add(new Users(23, "Linnell", "Labuschagne", "9730055423", "8808"));
        Userss.add(new Users(24, "Fritz", "De Ruel", "9589899296", "8352"));
        Userss.add(new Users(25, "Hewe", "Palmar", "9271316905", "9993"));
        Userss.add(new Users(26, "Marje", "Jeffers", "9649454254", "9701"));
        Userss.add(new Users(27, "Elwyn", "Barnsdale", "9665949314", "8482"));
        Userss.add(new Users(28, "Maximilian", "Sporrij", "9775317007", "5889"));
        Userss.add(new Users(29, "Sean", "Pringer", "9177877010", "3678"));
        Userss.add(new Users(30, "Karlis", "Jansie", "9674614740", "3528"));

        return Userss;
    }
}
