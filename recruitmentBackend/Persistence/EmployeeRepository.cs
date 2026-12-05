
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class EmployeeRepository : IEmployeeRepository
{
    private readonly ApplicationDbContext _db;

    public EmployeeRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Employee?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Employees
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Employee>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Employees
            .AsNoTracking()
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Employee employee, CancellationToken cancellationToken)
    {
        _db.Employees.Add(employee);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Employee employee, CancellationToken cancellationToken)
    {
        _db.Employees.Update(employee);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Employee employee, CancellationToken cancellationToken)
    {
        _db.Employees.Remove(employee);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToInterviewFeedbacksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.InterviewFeedbacks
            .Where(interviewFeedback =>
                request.ChildIds.Contains(interviewFeedback.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    interviewFeedback =>
                        EF.Property<Guid?>(
                            interviewFeedback,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromInterviewFeedbacksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.InterviewFeedbacks
            .Where(interviewFeedback =>
                request.ChildIds.Contains(interviewFeedback.Id) &&
                EF.Property<Guid?>(
                    interviewFeedback,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    interviewFeedback =>
                        EF.Property<Guid?>(
                            interviewFeedback,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToReferralsMadeAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Referrals
            .Where(referral =>
                request.ChildIds.Contains(referral.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    referral =>
                        EF.Property<Guid?>(
                            referral,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromReferralsMadeAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Referrals
            .Where(referral =>
                request.ChildIds.Contains(referral.Id) &&
                EF.Property<Guid?>(
                    referral,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    referral =>
                        EF.Property<Guid?>(
                            referral,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToOfferApprovalsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.OfferApprovals
            .Where(offerApproval =>
                request.ChildIds.Contains(offerApproval.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    offerApproval =>
                        EF.Property<Guid?>(
                            offerApproval,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromOfferApprovalsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.OfferApprovals
            .Where(offerApproval =>
                request.ChildIds.Contains(offerApproval.Id) &&
                EF.Property<Guid?>(
                    offerApproval,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    offerApproval =>
                        EF.Property<Guid?>(
                            offerApproval,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
