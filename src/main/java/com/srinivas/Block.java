package com.srinivas;
import java.util.Date;

public final class Block {

  public String hash;
  public String previoushash;
  private String data;
  private long timeStamp;
  private int nonce;

  public Block(String data, String previoushash) {
    this.data = data;
    this.previoushash = previoushash;
    this.timeStamp = new Date().getTime();
    this.hash = calculatehash();
  


  }
  public String calculatehash(){
    String calculatedhash = StringUtil.applysha256(
      previoushash+
      Long.toString(timeStamp)+
      Integer.toString(nonce)+
      data
    );
    return calculatedhash;
  }
  public void mineBlock(int difficulty){
    String target = new String(new char[difficulty]).replace('\0' , '0');
    while(!hash.substring(0 , difficulty).equals(target)){
      nonce++;
      hash = calculatehash();
    }
    System.out.println("Block mined!!: "+ hash);
  }

}
