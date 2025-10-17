package com.srinivas;

import java.util.ArrayList;
import com.google.gson.GsonBuilder;

public class App {
  public static ArrayList<Block> blockchain = new ArrayList<Block>();
  public static int difficulty = 5;

  public static void main(String[] args) {
    blockchain.add(new Block("First Block", "0"));
    System.out.println("Mining block 1");
    blockchain.get(0).mineBlock(difficulty);

    blockchain.add(new Block("second block", blockchain.get(blockchain.size() - 1).hash));
    System.out.println("Mining block 2");
    blockchain.get(1).mineBlock(difficulty);

    blockchain.add(new Block("third block", blockchain.get(blockchain.size() - 1).hash));
    System.out.println("Mining block 3");
    blockchain.get(2).mineBlock(difficulty);

    System.out.println("\nBlockChain is valid:" + isChainValid());


    String blockchainjson = new GsonBuilder().setPrettyPrinting().create().toJson(blockchain);
    System.out.println("\nThe block chain:");
    System.out.println(blockchainjson);

  }
  public static Boolean isChainValid(){
    Block previousblock;
    Block currentblock;
    String hashtarget = new String(new char[difficulty]).replace('\0' , '0');
    for(int i = 1 ; i< blockchain.size() ; i++){
        currentblock = blockchain.get(i);
        previousblock = blockchain.get(i-1);

        if(!currentblock.hash.equals(previousblock.calculatehash())){
            System.out.println("Current hashes not equal.");
            return false;
        }
        if(!previousblock.hash.equals(currentblock.previoushash)){
            System.out.println("Previous hashes not equal.");
            return false;
        }

        if(!currentblock.hash.substring(9,difficulty).equals(hashtarget)){
            System.out.println("this block has not been mined.");
            return false;
        }

    }
    return true;
  }

}

