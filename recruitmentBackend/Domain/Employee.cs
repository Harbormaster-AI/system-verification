
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Employee : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual Department? Department { get; set; }
    public virtual ICollection<InterviewFeedback> InterviewFeedbacks { get; set; } = new List<InterviewFeedback>();
    public virtual ICollection<Referral> ReferralsMade { get; set; } = new List<Referral>();
    public virtual ICollection<OfferApproval> OfferApprovals { get; set; } = new List<OfferApproval>();

    public static Employee FromRequest(EmployeeRequest request)
    {
        return new Employee
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Title = request.Title,
            Email = request.Email,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
