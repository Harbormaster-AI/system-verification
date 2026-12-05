
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Recruiter : IValidatableObject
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
    public virtual Organization? Organization { get; set; }
    public virtual Department? Department { get; set; }
    public virtual ICollection<JobRequisition> ManagedRequisitions { get; set; } = new List<JobRequisition>();
    public virtual ICollection<Application> OwnedApplications { get; set; } = new List<Application>();
    public virtual ICollection<Communication> Communications { get; set; } = new List<Communication>();
    public virtual SeniorityLevel? Seniority { get; set; }

    public static Recruiter FromRequest(RecruiterRequest request)
    {
        return new Recruiter
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
            Seniority = request.Seniority,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
