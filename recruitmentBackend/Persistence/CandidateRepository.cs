
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class CandidateRepository : ICandidateRepository
{
    private readonly ApplicationDbContext _db;

    public CandidateRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Candidate?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Candidates
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Candidate>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Candidates
            .AsNoTracking()
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Candidate candidate, CancellationToken cancellationToken)
    {
        _db.Candidates.Add(candidate);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Candidate candidate, CancellationToken cancellationToken)
    {
        _db.Candidates.Update(candidate);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Candidate candidate, CancellationToken cancellationToken)
    {
        _db.Candidates.Remove(candidate);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToApplicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Applications
            .Where(application =>
                request.ChildIds.Contains(application.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    application =>
                        EF.Property<Guid?>(
                            application,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromApplicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Applications
            .Where(application =>
                request.ChildIds.Contains(application.Id) &&
                EF.Property<Guid?>(
                    application,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    application =>
                        EF.Property<Guid?>(
                            application,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToResumesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Resumes
            .Where(resume =>
                request.ChildIds.Contains(resume.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    resume =>
                        EF.Property<Guid?>(
                            resume,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromResumesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Resumes
            .Where(resume =>
                request.ChildIds.Contains(resume.Id) &&
                EF.Property<Guid?>(
                    resume,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    resume =>
                        EF.Property<Guid?>(
                            resume,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToReferralsAsync(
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

    public async Task RemoveFromReferralsAsync(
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


    public async Task AddToCommunicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Communications
            .Where(communication =>
                request.ChildIds.Contains(communication.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    communication =>
                        EF.Property<Guid?>(
                            communication,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromCommunicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Communications
            .Where(communication =>
                request.ChildIds.Contains(communication.Id) &&
                EF.Property<Guid?>(
                    communication,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    communication =>
                        EF.Property<Guid?>(
                            communication,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
