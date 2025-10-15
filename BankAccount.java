
/**
 * Calculates a series of bank account related actions like withdrawing, depositing, and calculating interest rates.
 *
 * @author Thomas Dang
 * @version v1.0
 * @since 10/13/2025
 */
public class BankAccount
{
    // instance variables - replace the example below with your own
    private double balance;
    private double withdraw;
    private double deposit;
    private double interest;
    private double monthlyIntRate;

    /**
     * Default constructor for objects of class BankAccount
     */
    public BankAccount()
    {
        // initialise instance variables
        monthlyIntRate = 0.035/12;
    }
    /**
     * Constructor that accepts a whole number balance, with a double rate
     * @param inBalance, intRate
     */
    public BankAccount(int inBalance, double intRate){
        monthlyIntRate = (intRate / 100) / 12;
        balance = inBalance;
    }
    /**
     * Constructor that accepts a decimal number balance, with a double rate
     * @param inBalance, intRate
     */
    public BankAccount(double inBalance, double intRate){
        monthlyIntRate = (intRate / 100) / 12;
        balance = inBalance;
    }
    /**
     * Deposits whole based money into balance, adds the deposit amount onto the monthly deposits
     * @param add
     * 
     */
    public void makeDeposit(double add){
        balance += add;
        deposit += add;
    }
    /**
     * Deposits decimal based money into balance, adds the deposit amount onto the monthly deposits
     * @param add
     * 
     */
    public void makeDeposit(int add){
        balance += add;
        deposit += add;
    }
    /**
     * Withdraws whole based money from the balance, adds the withdraw amount onto the monthly withdraws
     * @param sub
     * 
     */
    public void makeWithdraw(double sub){
        balance -= sub;
        withdraw += sub;
    }
    /**
     * Withdraws decimal based money from the balance, adds the withdraw amount onto the monthly withdraws
     * @param sub
     * 
     */
    public void makeWithdraw(int sub){
        balance -= sub;
        withdraw += sub;
    }
    /**
     * Calculates interest. If balance is greater than 0, then the monthly interest is calculated and added into the interest and balance variables.
     * 
     *
     */
    public void calcInterest(){
        if (balance > 0){
            double monthsInterest = balance * monthlyIntRate;
            interest += monthsInterest;
            balance += monthsInterest;
        }
    }
    /**
     * Retrieves the balance
     * 
     * @return double balance
     */
    public double getBalance(){
        return balance;
    }
    /**
     * Retrieves the total money deposited
     * 
     * @return double deposit
     */
    public double getDeposit(){
        return deposit;
    }
    /**
     * Retrieves the total money withdrawn
     * 
     * @return double withdraw
     */
    public double getWithdraw(){
        return withdraw;
    }
    /**
     * Retrieves the interest accumalated
     * 
     * @return double interest
     */
    public double getInterest(){
        return interest;
    }
}