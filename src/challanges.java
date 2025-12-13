import java.util.*;

public class challanges {

    public void test1(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        List<String> splitS = List.of(s.split(""));

        int size = splitS.size();
        int firstStart=0;
        int firstEnd = (size/2);
        int endStart;
        if(size ==1 ){
            System.out.println("Yes");
            return;
        }else if (size%2==0){
            endStart = firstEnd;
        } else {
            endStart = firstEnd+1;
        }

        ArrayList<String> firstHalf = new ArrayList<>(splitS.subList(firstStart,firstEnd));
        ArrayList<String> secondHalf = new ArrayList<> (splitS.subList(endStart,size));
        Collections.reverse(secondHalf);
        if (firstHalf.equals(secondHalf)){
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }

    public void anagrams(){
        boolean isAnagrams = true;
        Scanner sc = new Scanner(System.in);
        String w1 = sc.nextLine();
        String w2 = sc.nextLine();

        HashMap<String,Integer> w1ChaMap = new HashMap<>();
        HashMap<String,Integer> w2ChaMap = new HashMap<>();

        String[] w1Char = w1.split("");
         for (String ch : w1Char){
             ch = ch.toLowerCase();
             if(w1ChaMap.containsKey(ch)){
                 w1ChaMap.put(ch,w1ChaMap.get(ch)+1);
             } else {
                 w1ChaMap.put(ch,1);
             }
         }

        String[] w2Char = w2.split("");
        for (String ch : w2Char){
            ch = ch.toLowerCase();
            if(w2ChaMap.containsKey(ch)){
                w2ChaMap.put(ch,w2ChaMap.get(ch)+1);
            } else {
                w2ChaMap.put(ch,1);
            }
        }

        if(w1ChaMap.size() == w2ChaMap.size()){
            Set<String> keys = w1ChaMap.keySet();
            for(String key : keys){
                if (!(w1ChaMap.containsKey(key) && w2ChaMap.containsKey(key)) || !Objects.equals(w1ChaMap.get(key), w2ChaMap.get(key))){
                    isAnagrams=false;
                }
            }
        } else {
            isAnagrams=false;
        }

        if (isAnagrams){
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
    }

    public void stringTokens(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String regex = "[!?,._'@ ]";
        ArrayList<String> sSplits = new ArrayList<>(List.of(s.split(regex)));
        sSplits.removeAll(Collections.singleton(""));
        sSplits.removeAll(Collections.singleton(" "));
        System.out.println(sSplits.size());
        for (String sSplit : sSplits){
            System.out.println(sSplit);
        }
    }

    public boolean canWin(int leap, int[] game){
        boolean[] visited = new boolean[game.length];
        return canWinFrom(0,leap,game,visited);
    }
    public boolean canWinFrom(int index, int leap, int[] game, boolean[] visited){

        if (index>=game.length) return true;

        if (index < 0 || game[index] == 1 || visited[index]) return false;

        visited[index] = true;

        return canWinFrom(index + 1,leap,game,visited) || canWinFrom(index - 1,leap,game,visited) || canWinFrom(index + leap,leap,game,visited);

    }

    public void oneDArray(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int queries = Integer.parseInt(s);
        ArrayList<String> outPuts = new ArrayList<>();
        for (int i = 0; i < queries; i++) {
            String[] input1 = sc.nextLine().split(" ");
            String[] aray = sc.nextLine().split(" ");
            int[] intArry = new int[aray.length];
            int arraySize = intArry.length;
            int leap = Integer.parseInt(input1[1]);

            for (int j = 0; j < aray.length; j++) {
                intArry[j] = Integer.parseInt(aray[j]);
            }

            System.out.println(canWin(leap,intArry) ? "YES" : "NO");

//            if (leap==1 && Arrays.asList(intArry).contains(1)){
//                outPuts.add("NO");
//            } else {
//                for (int j = 1; j <= arraySize; j++) {
//                    if(j == arraySize){
//                        outPuts.add("YES");
//                        break;
//                    } else if (intArry[j]==1) {
//                        if(j+leap-1>= arraySize){
//                            outPuts.add("YES");
//                            break;
//                        }
//                        if (intArry[j+leap-1] == 0) {
//                            j=j+leap-1;
//                        } else {
//                            for(int k = j; k>=j-leap-1 && k>0; k--){
//                                if(intArry[k] != 1 && intArry[k+leap-1] == 0){
//                                    j = k+leap-1;
//                                    break;
//                                }
//                            }
//                            if(intArry[j] == 1){
//                                outPuts.add("NO");
//                                break;
//                            }
//                        }
//                    }
//                }
//            }
//        }
//
//        for(String out : outPuts){
//            System.out.println(out);


        }
    }
}

