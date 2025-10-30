package service;


import dao.AccountDAO;
import dao.TransactionManager;
import model.Account;

public class AccountService {

    AccountDAO dao = new AccountDAO();
    public void createAccount(int personId, int balance){
        dao.createAccount(new Account(personId,balance));
    }

    public int getBalanceFromPersonId(int personId){
        return dao.getBalanceById(personId);
    }


    public void transfer(int fromAccount, int toAccount, int amount){

        try{
            TransactionManager.begin();

            dao.adjustBalance(fromAccount,-amount);

            dao.adjustBalance(toAccount,amount);

            TransactionManager.commit();
            System.out.println("Transfer complete");

        }catch(Exception e){
            TransactionManager.rollback();
            System.out.println("transfer failed");
            e.printStackTrace();
        }
    }
}
