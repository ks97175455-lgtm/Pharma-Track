package co6_dp_greedy;

import java.util.PriorityQueue;

public class HuffmanCoding {

    class Node{

        char character;
        int frequency;

        Node left;
        Node right;

        Node(char character,
             int frequency){

            this.character=character;
            this.frequency=frequency;
        }
    }

    public void buildTree(){

        char[] chars={
                'A',
                'B',
                'C',
                'D',
                'E',
                'F'
        };

        int[] freq={
                5,
                9,
                12,
                13,
                16,
                45
        };

        PriorityQueue<Node> pq=
                new PriorityQueue<>(
                        (a,b)->
                                a.frequency-
                                        b.frequency);

        for(int i=0;i<chars.length;i++){

            pq.add(
                    new Node(
                            chars[i],
                            freq[i]));
        }

        while(pq.size()>1){

            Node left=pq.poll();

            Node right=pq.poll();

            Node parent=
                    new Node(
                            '-',
                            left.frequency+
                                    right.frequency);

            parent.left=left;
            parent.right=right;

            pq.add(parent);
        }

        System.out.println(
                "\nHuffman Tree Created Successfully.");
    }
}