
package model

import (
    "time"
)

//==============================================================
// Invoice Declaration
//==============================================================
type Invoice struct {
    BaseModel
     InvoiceNumber              string
    DueDate              time.Time
    TotalDue          Money `gorm:"embedded;embeddedPrefix:invoice_totalDue"`
    BillingAccountId           *uint
    BillingAccount             *BillingAccount `gorm:"foreignKey:BillingAccountId"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`
     Payments             []Payment `gorm:"foreignKey:PaymentsFromInvoiceId"`
    Status              InvoiceStatus

// parent associations as their child
    InvoicesFromBillingAccountId    *uint

}

