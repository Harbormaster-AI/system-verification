import React, { Component } from 'react'
import FundsTransferService from '../services/FundsTransferService';

class CreateFundsTransferComponent extends Component {
    constructor(props) {
        super(props)

        this.state = {
            // step 2
            id: this.props.match.params.id,
                transferReference: '',
                amount: '',
                requestedDate: '',
                executionDate: '',
                purpose: '',
                feeAmount: '',
                method: '',
                status: ''
        }
        this.changetransferReferenceHandler = this.changetransferReferenceHandler.bind(this);
        this.changeamountHandler = this.changeamountHandler.bind(this);
        this.changerequestedDateHandler = this.changerequestedDateHandler.bind(this);
        this.changeexecutionDateHandler = this.changeexecutionDateHandler.bind(this);
        this.changepurposeHandler = this.changepurposeHandler.bind(this);
        this.changefeeAmountHandler = this.changefeeAmountHandler.bind(this);
        this.changeMethodHandler = this.changeMethodHandler.bind(this);
        this.changeStatusHandler = this.changeStatusHandler.bind(this);
    }

    // step 3
    componentDidMount(){

        // step 4
        if(this.state.id === '_add'){
            return
        }else{
            FundsTransferService.getFundsTransferById(this.state.id).then( (res) =>{
                let fundsTransfer = res.data;
                this.setState({
                    transferReference: fundsTransfer.transferReference,
                    amount: fundsTransfer.amount,
                    requestedDate: fundsTransfer.requestedDate,
                    executionDate: fundsTransfer.executionDate,
                    purpose: fundsTransfer.purpose,
                    feeAmount: fundsTransfer.feeAmount,
                    method: fundsTransfer.method,
                    status: fundsTransfer.status
                });
            });
        }        
    }
    saveOrUpdateFundsTransfer = (e) => {
        e.preventDefault();
        let fundsTransfer = {
                fundsTransferId: this.state.id,
                transferReference: this.state.transferReference,
                amount: this.state.amount,
                requestedDate: this.state.requestedDate,
                executionDate: this.state.executionDate,
                purpose: this.state.purpose,
                feeAmount: this.state.feeAmount,
                method: this.state.method,
                status: this.state.status
            };
        console.log('fundsTransfer => ' + JSON.stringify(fundsTransfer));

        // step 5
        if(this.state.id === '_add'){
            fundsTransfer.fundsTransferId=''
            FundsTransferService.createFundsTransfer(fundsTransfer).then(res =>{
                this.props.history.push('/fundsTransfers');
            });
        }else{
            FundsTransferService.updateFundsTransfer(fundsTransfer).then( res => {
                this.props.history.push('/fundsTransfers');
            });
        }
    }
    
    changetransferReferenceHandler= (event) => {
        this.setState({transferReference: event.target.value});
    }
    changeamountHandler= (event) => {
        this.setState({amount: event.target.value});
    }
    changerequestedDateHandler= (event) => {
        this.setState({requestedDate: event.target.value});
    }
    changeexecutionDateHandler= (event) => {
        this.setState({executionDate: event.target.value});
    }
    changepurposeHandler= (event) => {
        this.setState({purpose: event.target.value});
    }
    changefeeAmountHandler= (event) => {
        this.setState({feeAmount: event.target.value});
    }
    changeMethodHandler= (event) => {
        this.setState({method: event.target.value});
    }
    changeStatusHandler= (event) => {
        this.setState({status: event.target.value});
    }

    cancel(){
        this.props.history.push('/fundsTransfers');
    }

    getTitle(){
        if(this.state.id === '_add'){
            return <h3 className="text-center">Add FundsTransfer</h3>
        }else{
            return <h3 className="text-center">Update FundsTransfer</h3>
        }
    }
    render() {
        return (
            <div>
                <br></br>
                   <div className = "container">
                        <div className = "row">
                            <div className = "card col-md-6 offset-md-3 offset-md-3">
                                {
                                    this.getTitle()
                                }
                                <div className = "card-body">
                                    <form>
                                        <div className = "form-group">
                                            <label> transferReference:&emsp; </label>
                                                <input placeholder="transferReference" name="transferReference" className="form-control" value={this.state.transferReference} onChange={this.changetransferReferenceHandler}/>

 		<div *ngIf="${formName}.controls['transferReference'].invalid && (${formName}.controls['transferReference'].dirty || ${formName}.controls['transferReference'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['transferReference'].errors.required">
    			transferReference is required.
			</div>
		</div>
                                            <label> amount:&emsp; </label>
                                                <input placeholder="amount" name="amount" className="form-control" value={this.state.amount} onChange={this.changeamountHandler}/>

 		<div *ngIf="${formName}.controls['amount'].invalid && (${formName}.controls['amount'].dirty || ${formName}.controls['amount'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['amount'].errors.required">
    			amount is required.
			</div>
		</div>
                                            <label> requestedDate:&emsp; </label>
                                                <input type="date" placeholder="requestedDate" name="requestedDate" className="form-control" value={this.state.requestedDate} onChange={this.changerequestedDateHandler}/>

 		<div *ngIf="${formName}.controls['requestedDate'].invalid && (${formName}.controls['requestedDate'].dirty || ${formName}.controls['requestedDate'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['requestedDate'].errors.required">
    			requestedDate is required.
			</div>
		</div>
                                            <label> executionDate:&emsp; </label>
                                                <input type="date" placeholder="executionDate" name="executionDate" className="form-control" value={this.state.executionDate} onChange={this.changeexecutionDateHandler}/>

 		<div *ngIf="${formName}.controls['executionDate'].invalid && (${formName}.controls['executionDate'].dirty || ${formName}.controls['executionDate'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['executionDate'].errors.required">
    			executionDate is required.
			</div>
		</div>
                                            <label> purpose:&emsp; </label>
                                                <input placeholder="purpose" name="purpose" className="form-control" value={this.state.purpose} onChange={this.changepurposeHandler}/>

 		<div *ngIf="${formName}.controls['purpose'].invalid && (${formName}.controls['purpose'].dirty || ${formName}.controls['purpose'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['purpose'].errors.required">
    			purpose is required.
			</div>
		</div>
                                            <label> feeAmount:&emsp; </label>
                                                <input placeholder="feeAmount" name="feeAmount" className="form-control" value={this.state.feeAmount} onChange={this.changefeeAmountHandler}/>

 		<div *ngIf="${formName}.controls['feeAmount'].invalid && (${formName}.controls['feeAmount'].dirty || ${formName}.controls['feeAmount'].touched)" class="alert alert-danger">
			<div *ngIf="${formName}.controls['feeAmount'].errors.required">
    			feeAmount is required.
			</div>
		</div>
                                            <label> Method:&emsp; </label>
                                                <select value={this.state.method} onChange={this.changeMethodHandler}>
                      <option name="Method" className="form-control" >
                          InternalTransfer
                      </option>
                      <option name="Method" className="form-control" >
                          ACH
                      </option>
                      <option name="Method" className="form-control" >
                          Wire
                      </option>
                      <option name="Method" className="form-control" >
                          SEPA
                      </option>
                      <option name="Method" className="form-control" >
                          SWIFT
                      </option>
                      <option name="Method" className="form-control" >
                          Card
                      </option>
                      <option name="Method" className="form-control" >
                          Cash
                      </option>
                      <option name="Method" className="form-control" >
                          Check
                      </option>
                      <option name="Method" className="form-control" >
                          MobileWallet
                      </option>
                    </select>

                                            <label> Status:&emsp; </label>
                                                <select value={this.state.status} onChange={this.changeStatusHandler}>
                      <option name="Status" className="form-control" >
                          Initiated
                      </option>
                      <option name="Status" className="form-control" >
                          InProcess
                      </option>
                      <option name="Status" className="form-control" >
                          Settled
                      </option>
                      <option name="Status" className="form-control" >
                          Failed
                      </option>
                      <option name="Status" className="form-control" >
                          Reversed
                      </option>
                      <option name="Status" className="form-control" >
                          Cancelled
                      </option>
                    </select>

                                        </div>

                                        <button className="btn btn-outline-success" onClick={this.saveOrUpdateFundsTransfer}>Save</button>
                                        <button className="btn btn-danger" onClick={this.cancel.bind(this)} style={{marginLeft: "10px"}}>Cancel</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                   </div>
            </div>
        )
    }
}

export default CreateFundsTransferComponent
