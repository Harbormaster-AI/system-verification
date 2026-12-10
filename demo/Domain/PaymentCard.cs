
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class PaymentCard : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long PaymentcardId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual CardPAN CardNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string EmbossedName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual int ExpiryMonth { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual int ExpiryYear { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Bank? Bank { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? Account { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? Customer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Transaction> Transactions { get; set; } = new List<Transaction>();
    [Length(0, int.MaxValue)]
    public virtual CardType? CardType { get; set; }
    [Length(0, int.MaxValue)]
    public virtual CardStatus? CardStatus { get; set; }
    [Length(0, int.MaxValue)]
    public virtual CardNetwork? Network { get; set; }

    public static PaymentCard FromRequest(PaymentCardRequest request)
    {
        return new PaymentCard
        {
            Id = request.Id,
            CardNumber = request.CardNumber,
            EmbossedName = request.EmbossedName,
            ExpiryMonth = request.ExpiryMonth,
            ExpiryYear = request.ExpiryYear,
            CardType = request.CardType,
            CardStatus = request.CardStatus,
            Network = request.Network,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
