import java.util.Scanner;

public class UserInputLeakyBucket
{
    public static void main(String[] args)
    {
        int i;
        int a[] = new int[20];
        int bucket_remainder = 0, Bucket_capacity = 4, rate = 3, sent, receive;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of packets");
        int n = in.nextInt();
        System.out.println("Enter the size of each packet");
        for (i = 1; i <= n; i++)
            a[i] = in.nextInt();
        System.out.println("\nClock\tPacket Size\tAccept/Drop\tSent\tRemaining\n");
        for (i = 1; i <= n; i++)
        {
            if (a[i] != 0)
            {
                if (bucket_remainder + a[i] > Bucket_capacity)
                    receive = -1;
                else
                {
                    receive = a[i];
                    bucket_remainder += a[i];
                }
            }
            else
                receive = 0;
            if (bucket_remainder != 0)
            {
                if (bucket_remainder < rate)
                {
                    sent = bucket_remainder;
                    bucket_remainder = 0;
                }
                else
                {
                    sent = rate;
                    bucket_remainder = bucket_remainder - rate;
                }
            }
            else
                sent = 0;
            if (receive == -1)
                System.out.println(+i + "\t\t" + a[i] + "\t  dropped\t" + sent + "\t" + bucket_remainder);
            else
                System.out.println(+i + "\t\t" + a[i] + "\t\t" + receive + "\t" + sent + "\t" + bucket_remainder);
        }
        in.close();
    }
}