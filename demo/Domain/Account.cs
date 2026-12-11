
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class Account : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long AccountId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual AccountNumber AccountNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual IBAN Iban { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string AccountName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Currency { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly OpenedOn { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly ClosedOn { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Bank? Bank { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Branch? Branch { get; set; }
    [Length(0, int.MaxValue)]
    public virtual BankingProduct? Product { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Customer> Owners { get; set; } = new List<Customer>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<Transaction> Transactions { get; set; } = new List<Transaction>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<AccountStatement> Statements { get; set; } = new List<AccountStatement>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<StandingInstruction> StandingInstructions { get; set; } = new List<StandingInstruction>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<FeeCharge> FeeCharges { get; set; } = new List<FeeCharge>();
    [Length(0, int.MaxValue)]
    public virtual AccountType? AccountType { get; set; }
    [Length(0, int.MaxValue)]
    public virtual AccountOwnershipType? OwnershipType { get; set; }
    [Length(0, int.MaxValue)]
    public virtual AccountStatus? Status { get; set; }

    public static Account FromRequest(AccountRequest request)
    {
        return new Account
        {
            Id = request.Id,
            AccountNumber = request.AccountNumber,
            Iban = request.Iban,
            AccountName = request.AccountName,
            Currency = request.Currency,
            OpenedOn = request.OpenedOn,
            ClosedOn = request.ClosedOn,
            AccountType = request.AccountType,
            OwnershipType = request.OwnershipType,
            Status = request.Status,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
