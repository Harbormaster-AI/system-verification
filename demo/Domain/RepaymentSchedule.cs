
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class RepaymentSchedule : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long RepaymentscheduleId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual int InstallmentNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly DueDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money PrincipalDue { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money InterestDue { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money TotalDue { get; set; }
    [Length(0, int.MaxValue)]
    public virtual LoanAccount? LoanAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual LoanPayment? Payment { get; set; }
    [Length(0, int.MaxValue)]
    public virtual InstallmentStatus? Status { get; set; }

    public static RepaymentSchedule FromRequest(RepaymentScheduleRequest request)
    {
        return new RepaymentSchedule
        {
            Id = request.Id,
            InstallmentNumber = request.InstallmentNumber,
            DueDate = request.DueDate,
            PrincipalDue = request.PrincipalDue,
            InterestDue = request.InterestDue,
            TotalDue = request.TotalDue,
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
