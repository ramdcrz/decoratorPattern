# decoratorPattern
<b>CIMB with Decorator Pattern</b>

<p><b>Background:</b>
  CIMB is a digital bank that offers GSave and UpSave savings accounts. As with a typical Savings Account, it contains accountNumber, accountName, and a balance for that account.
  <ul>
    <li>The typical savings account offers an interest rate of 1%.</li>
    <li>The benefits of the typical savings account is the same with the "Standard Savings Account" as compared to other banks.</li>
    <li>The GSave account offers an interest rate of 2.5%.</li>
    <li>Benefits include the "Standard Savings Account" plus access to "GCash transfer".</li>
    <li>The UpSave account offers the highest interest rate of 4.0%.</li>
    <li>Benefits include the "Standard Savings Account" plus "with Insurance".</li>
  </ul>
</p>

<p><b>Description of the following methods:</b>
<ol>
  <li><b>showAccountType()</b> - Either returns "Savings Account", "GSave" or "UpSave"</li>
  <li><b>getInterestRate()</b> - Either returns 1% for Savings Account; 2.5% for GSave; 4.0% UpSave</li>
  <li><b>getBalance()</b> - Returns the balance of the account set.</li>
  <li><b>showBenefits()</b> - Either returns "Standard Savings Account" for Savings Account;
		    benefits offered by savings account + "GSave Transfer";
                            benefits offered by savings account + "With Insurance";</li>
  <li><b>computeBalanceWithInterest()</b> - Returns new balance by computing the balance plus the interest depending on the interest rate.</li>
  <li><b>showInfo()</b> - Returns details of account number, account name, and balance.</li>
</ol>

<p><b>BankAcountDecorator</b> must be an interface.</p>

<p>Follow instructions. You are not allowed to insert other methods except what is stated in the diagram (setters and getters are allowed).</p>

## UML Diagram
![alt text](https://github.com/ramdcrz/decoratorPattern/blob/main/decoratorPattern_UML.png?raw=true)
