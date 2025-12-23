import java.util.Locale;

public class Santa {
    public static void main(String[] args) {
        String[][] messages = {{"merry chriStMas", "haPpy holiDAys"},
                {"happy nEw year", "best wisHes"},
                {"chrIstmas is coming", "joy and waRmth"}};

        String TREE="\uD83C\uDF84";
        String FIREWORKS="\uD83C\uDF86";


        for (int i=0; i< messages.length;i++){
            for (int j=0; j< messages[i].length;j++){
                String msg=messages[i][j].toLowerCase();
                msg=msg.substring(0,1).toUpperCase()+msg.substring(1);
                if (msg.toLowerCase().contains("christmas")){
                    msg +=" "+ TREE;
                }
                if (msg.toLowerCase().contains("new year")){
                    msg+= " "+ FIREWORKS;
                }
                System.out.print(msg);
                if (j< messages.length-1){
                    System.out.print(" | ");
                }
            }
            System.out.println();
        }
    }
}
