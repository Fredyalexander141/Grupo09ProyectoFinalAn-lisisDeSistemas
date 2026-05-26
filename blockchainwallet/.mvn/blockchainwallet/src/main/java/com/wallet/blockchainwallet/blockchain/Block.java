package com.wallet.blockchainwallet.blockchain;

import java.time.LocalDateTime;

public class Block {

    private int index;
    private String timestamp;
    private String data;
    private String previousHash;
    private String hash;

    public Block(int index, String data, String previousHash, String hash) {
        this.index = index;
        this.data = data;
        this.previousHash = previousHash;
        this.hash = hash;
        this.timestamp = LocalDateTime.now().toString();
    }

    public int getIndex() {
        return index;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getData() {
        return data;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public String getHash() {
        return hash;
    }
}