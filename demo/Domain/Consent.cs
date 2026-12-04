
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class Consent : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long ConsentId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly GrantedOn { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly ExpiresOn { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? Customer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Bank? Bank { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Account> AuthorizedAccounts { get; set; } = new List<Account>();
    [Length(0, int.MaxValue)]
    public virtual ThirdPartyProvider? ThirdPartyProvider { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ConsentType? ConsentType { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ConsentStatus? Status { get; set; }

    public static Consent FromRequest(ConsentRequest request)
    {
        return new Consent
        {
            Id = request.Id,
            GrantedOn = request.GrantedOn,
            ExpiresOn = request.ExpiresOn,
            ConsentType = request.ConsentType,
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
