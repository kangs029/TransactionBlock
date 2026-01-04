# Part 1 – Problem Statement (Correctly Framed)

- You are given a list of N transactions.
- Each transaction has the following attributes:
    - id – unique identifier
    - size – space it occupies in the block
    - fee – reward earned if the transaction is included
- You are also given a blockSize, which is the maximum total size of transactions that can fit in a block.

## Objective
Select a subset of transactions such that:
- The sum of sizes does not exceed blockSize
- The total fee is maximized

### Constraints / Expectations
- N can be large

# Part 2 a - Parent child relationship
- for a child transaction to complete a parent transaction must be completed first.

# part 2 b 
- Selection decisions are made using combined fee/size of parent–child chains (CPFP)
- A low-fee parent transaction may still be included if a high-fee child depends on it, because miners evaluate the combined fee 
  and size of the entire parent–child chain.

