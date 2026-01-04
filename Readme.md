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
    ### Why recomputing package fee rates is REQUIRED
    - A packages for a transaction t is: t + all its unconfirmed ancestors
    - Example: Transactions: 
                    P (size=40, fee=1)
                    C1 (size=10, fee=50)  -> child of P
                    C2 (size=10, fee=60)  -> child of P

                Initial packages:
                    package(C1) = {P, C1}
                    size = 50, fee = 51, feerate = 1.02

                    package(C2) = {P, C2}
                    size = 50, fee = 61, feerate = 1.22

            - Suppose miner picks package(C2) first.
            - Now: P and C2 are confirmed.They are removed from the mempool
            - What is the new package for C1?
                    package(C1) = {C1}   // P is already confirmed
                    size = 10
                    fee  = 50
                    feerate = 5.0

            -This is why recomputation is mandatory
            -If you do not recompute: You will continue to treat C1 as {P + C1}

# Part 3: 
- You are given a chain of dependent transactions: P → C1 → C2 → … → Cn
- A miner will include the entire chain only if the effective feerate of the chain is competitive.
- What minimum fee must Cn pay so that the miner is incentivized to include the whole chain in the block?