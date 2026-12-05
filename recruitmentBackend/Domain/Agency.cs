
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Agency : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    public required virtual URL Website { get; set; }
    public virtual ICollection<AgencyRecruiter> Recruiters { get; set; } = new List<AgencyRecruiter>();
    public virtual ICollection<VendorAgreement> VendorAgreements { get; set; } = new List<VendorAgreement>();
    public virtual ICollection<BackgroundCheck> BackgroundChecks { get; set; } = new List<BackgroundCheck>();
    public virtual AgencyType? AgencyType { get; set; }

    public static Agency FromRequest(AgencyRequest request)
    {
        return new Agency
        {
            Id = request.Id,
            Name = request.Name,
            Website = request.Website,
            AgencyType = request.AgencyType,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
