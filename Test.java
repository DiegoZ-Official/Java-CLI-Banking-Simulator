//Project 2 CSC3020
//Diego Zamudio
//hh7246
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class Test {
    public static void main(String[] args) {

        String simulatedUserInput =
                //Account Creation Test
                "1\nuser1\nPassword123!@\n" + //First account created
                "1\nuser2\nPassword123!@\n" + //Second account created

                //Log in test
                "2\nuser1\nPassword123!@\n" + //Log in with user1

                //Deposit Test
                "1\n1\n100\n" +               //Direct deposit 100
                "1\n2\n100\n" +               //Cash deposit 100

                //Withdraw Test
                "2\n1\n50\n" +                //Direct withdraw 50
                "2\n2\n50\n" +                //Cash withdraw 50

                //Check Balance Test
                "3\n" +                       //Check balance

                //Wire Transfer Test
                "4\n1\n2\n2\n25\n" +          //Wire Transfer: Direct Deposit to user2
                "4\n2\n2\n2\n5\n" +           //Wire Transfer: Direct Withdraw from user2
                "3\n" +                       //Check balance confirming Wire Transfers

                //Fail Wire Transfer Test
                "4\n1\n2\n2\n10000000\n" +    //Fail Wire Transfer Deposit due to insufficient funds
                "4\n2\n2\n2\n10000000\n" +    //Fail Wire Transfer Withdraw due to insufficient funds
                "4\n1\n4\n5\n100\n" +         //Target account not found

                //Fail Withdrawal
                "2\n1\n5000\n" +              //Withdrawal failure due to insufficient funds

                //Log Out
                "5\n" +                       //Log out

                //Fail Log in
                "2\nuser2\nWrong\n" +         //Failed login for user2

                //Fail Set Password
                "1\nuser3\nwrong\nPassword123!@\n" + //Fail password set then correct

                //Exit
                "3\n"; //Exit


        InputStream in = new ByteArrayInputStream(simulatedUserInput.getBytes());
        System.setIn(in);
        Main.main(new String[]{});
    }
}