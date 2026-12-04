
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class Dispute : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long DisputeId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string DisputeReference { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly RaisedOn { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Reason { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Transaction? Transaction { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? Customer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? Account { get; set; }
    [Length(0, int.MaxValue)]
    public virtual PaymentCard? PaymentCard { get; set; }
    [Length(0, int.MaxValue)]
    public virtual DisputeStatus? Status { get; set; }

    public static Dispute FromRequest(DisputeRequest request)
    {
        return new Dispute
        {
            Id = request.Id,
            DisputeReference = request.DisputeReference,
            RaisedOn = request.RaisedOn,
            Reason = request.Reason,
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
