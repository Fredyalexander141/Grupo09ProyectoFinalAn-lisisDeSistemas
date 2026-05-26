package com.wallet.blockchainwallet.service;

import com.wallet.blockchainwallet.blockchain.Block;
import com.wallet.blockchainwallet.blockchain.HashUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlockchainService {

    private final List<Block> blockchain = new ArrayList<>();

    public BlockchainService() {

        Block genesis = new Block(
                0,
                "Genesis Block",
                "0",
                HashUtil.sha256("Genesis Block")
        );

        blockchain.add(genesis);
    }

    public Block addBlock(String data) {

        Block previousBlock = blockchain.get(blockchain.size() - 1);

        String hash = HashUtil.sha256(
                data + previousBlock.getHash()
        );

        Block newBlock = new Block(
                blockchain.size(),
                data,
                previousBlock.getHash(),
                hash
        );

        blockchain.add(newBlock);

        return newBlock;
    }

    public List<Block> getBlockchain() {
        return blockchain;
    }
}