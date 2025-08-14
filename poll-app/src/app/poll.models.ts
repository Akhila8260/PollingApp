export interface OptionVote{
    optionText: string;
    votecount:number;
}


export interface Poll {
    id:number;
    questions: string;
    options: OptionVote[];
}
