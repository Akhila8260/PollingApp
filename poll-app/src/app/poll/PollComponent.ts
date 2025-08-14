import { Component, OnInit } from '@angular/core';
import { Pollservice } from '../pollservice';
import { Poll } from '../poll.models';  // <-- Make sure this path is correct
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-poll',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './poll.html',
  styleUrls: ['./poll.css']
})
export class PollComponent implements OnInit {

  newpoll: Poll={
    id:0,
    questions:'',
    options:[
      {optionText:'',votecount:0},
      
    ]
  }
  newpolls: Poll[] = [];

  constructor(private pollService: Pollservice) {}
  ngOnInit(): void {
    this.loadPolls();
  }


  loadPolls() {
    this.pollService.getPolls().subscribe({
      next: (data) => {
        this.newpolls = data;
      },
      error: (error) => {
        console.log('Error Fetching polls:', error);
      }
    });
  }
  createPoll(){
    this.pollService.createPoll(this.newpoll).subscribe({
      next:(createdPoll)=>{
        debugger;
        this.newpolls.push(createdPoll);
        console.log("Saving poll data : >>>>>>>>>>>",createdPoll);
        
        this.resetPoll();
      },
      error:(error)=>{
        console.error("Error creating Polls:",error);

      }
   } );
      
  }
  resetPoll(){
    this.newpoll={
    id:0,
    questions:'',
    options:[
      {optionText:'',votecount:0},
      {optionText:'',votecount:0},
      {optionText:'',votecount:0},
      {optionText:'',votecount:0}
    ]
  }
}
  addOption() {
    this.newpoll.options.push({optionText:'',votecount:0});

  }
  vote(pollId: number, optionIndex: number): void {
  const votePayload = {
    pollid: pollId,
    optionIndex: optionIndex
  };

  this.pollService.vote(votePayload).subscribe({
    next: () => {
      const poll = this.newpolls.find(p => p.id === pollId);
      if (poll) {
        poll.options[optionIndex].votecount++;
      }
    },
    error: (error) => {
      console.error("Error voting on poll:", error);
    }
  });
}


  trackByIndex(index:number):number{
    return index;
  }
  
}
