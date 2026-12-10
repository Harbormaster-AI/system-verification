
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class Transaction : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long TransactionId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly BookingDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly ValueDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money Amount { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Description { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? Account { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ExternalAccount? ExternalCounterparty { get; set; }
    [Length(0, int.MaxValue)]
    public virtual PaymentCard? PaymentCard { get; set; }
    [Length(0, int.MaxValue)]
    public virtual FundsTransfer? FundsTransfer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual FXTrade? FxTrade { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Dispute? Dispute { get; set; }
    [Length(0, int.MaxValue)]
    public virtual TransactionDirection? Direction { get; set; }
    [Length(0, int.MaxValue)]
    public virtual TransactionType? TransactionType { get; set; }
    [Length(0, int.MaxValue)]
    public virtual TransactionStatus? Status { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ChannelType? Channel { get; set; }

    public static Transaction FromRequest(TransactionRequest request)
    {
        return new Transaction
        {
            Id = request.Id,
            BookingDate = request.BookingDate,
            ValueDate = request.ValueDate,
            Amount = request.Amount,
            Description = request.Description,
            Direction = request.Direction,
            TransactionType = request.TransactionType,
            Status = request.Status,
            Channel = request.Channel,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
