
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class FundsTransfer : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long FundstransferId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string TransferReference { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money Amount { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly RequestedDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly ExecutionDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Purpose { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money FeeAmount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? SourceAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? DestinationAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ExternalAccount? ExternalBeneficiary { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? InitiatedBy { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Transaction> Transactions { get; set; } = new List<Transaction>();
    [Length(0, int.MaxValue)]
    public virtual PaymentMethod? Method { get; set; }
    [Length(0, int.MaxValue)]
    public virtual PaymentStatus? Status { get; set; }

    public static FundsTransfer FromRequest(FundsTransferRequest request)
    {
        return new FundsTransfer
        {
            Id = request.Id,
            TransferReference = request.TransferReference,
            Amount = request.Amount,
            RequestedDate = request.RequestedDate,
            ExecutionDate = request.ExecutionDate,
            Purpose = request.Purpose,
            FeeAmount = request.FeeAmount,
            Method = request.Method,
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
