
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class RecruiterRepository : IRecruiterRepository
{
    private readonly ApplicationDbContext _db;

    public RecruiterRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Recruiter?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Recruiters
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Recruiter>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Recruiters
            .AsNoTracking()
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Recruiter recruiter, CancellationToken cancellationToken)
    {
        _db.Recruiters.Add(recruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Recruiter recruiter, CancellationToken cancellationToken)
    {
        _db.Recruiters.Update(recruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Recruiter recruiter, CancellationToken cancellationToken)
    {
        _db.Recruiters.Remove(recruiter);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToManagedRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromManagedRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id) &&
                EF.Property<Guid?>(
                    jobRequisition,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToOwnedApplicationsAsync(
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

    public async Task RemoveFromOwnedApplicationsAsync(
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
