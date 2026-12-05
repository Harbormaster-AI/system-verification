
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class AgencyRecruiterRepository : IAgencyRecruiterRepository
{
    private readonly ApplicationDbContext _db;

    public AgencyRecruiterRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<AgencyRecruiter?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.AgencyRecruiters
            .Include(x => x.Agency)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<AgencyRecruiter>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.AgencyRecruiters
            .AsNoTracking()
            .Include(x => x.Agency)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken)
    {
        _db.AgencyRecruiters.Add(agencyRecruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken)
    {
        _db.AgencyRecruiters.Update(agencyRecruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken)
    {
        _db.AgencyRecruiters.Remove(agencyRecruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToSubmittedApplicationsAsync(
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

    public async Task RemoveFromSubmittedApplicationsAsync(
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

}
