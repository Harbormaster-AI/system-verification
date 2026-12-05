
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class AgencyRecruiter : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
    public virtual Agency? Agency { get; set; }
    public virtual ICollection<Application> SubmittedApplications { get; set; } = new List<Application>();
    public virtual ICollection<Referral> Referrals { get; set; } = new List<Referral>();

    public static AgencyRecruiter FromRequest(AgencyRecruiterRequest request)
    {
        return new AgencyRecruiter
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
