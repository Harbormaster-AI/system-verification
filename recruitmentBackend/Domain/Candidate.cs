
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Candidate : IValidatableObject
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
    [Required]
    public required virtual Address Location { get; set; }
    [Required]
    public required virtual URL Linkedin { get; set; }
    public virtual ICollection<Application> Applications { get; set; } = new List<Application>();
    public virtual ICollection<Resume> Resumes { get; set; } = new List<Resume>();
    public virtual ICollection<Referral> Referrals { get; set; } = new List<Referral>();
    public virtual ICollection<Communication> Communications { get; set; } = new List<Communication>();
    public virtual WorkAuthorizationStatus? WorkAuthorization { get; set; }
    public virtual RelocationPreference? RelocationPreference { get; set; }

    public static Candidate FromRequest(CandidateRequest request)
    {
        return new Candidate
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Email = request.Email,
            Phone = request.Phone,
            Location = request.Location,
            Linkedin = request.Linkedin,
            WorkAuthorization = request.WorkAuthorization,
            RelocationPreference = request.RelocationPreference,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
