
package model

import (

            
                            
                            
                    
                    
                            
                            
                    
                    
                                            "github.com/shopspring/decimal"
                                    
                            
                    
                            
                            
                    
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                            
                            
                    
                    
                            
                                "time"
                                                
                            
                    )

type PolicyNumber struct {
     Value              string

// parent associations as their child

}
type ClaimNumber struct {
     Value              string

// parent associations as their child

}
type Money struct {
     Amount              decimal.Decimal
    Currency              string

// parent associations as their child

}
type Address struct {
     Street              string
    City              string
    State              string
    PostalCode              string
    Country              string

// parent associations as their child

}
type DateRange struct {
     StartDate              time.Time
    EndDate              time.Time

// parent associations as their child

}
type Percentage struct {
     Value              decimal.Decimal

// parent associations as their child

}
