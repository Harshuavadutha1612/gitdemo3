class ReverseNumber
{
    public static void main(String args[])
    {
        int n = Integer.parseInt(args[0]);  // Takes first command-line argument
        int rev = 0;
        int r;

        while(n > 0)
        {
            r = n % 10;          // Get last digit
            rev = (rev * 10) + r; // Append digit to reversed number
            n = n / 10;          // Remove last digit
        }

        System.out.println("Reverse number:" + rev);
    }
}

