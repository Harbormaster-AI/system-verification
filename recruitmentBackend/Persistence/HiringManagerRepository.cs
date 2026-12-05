
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class HiringManagerRepository : IHiringManagerRepository
{
    private readonly ApplicationDbContext _db;

    public HiringManagerRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<HiringManager?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.HiringManagers
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<HiringManager>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.HiringManagers
            .AsNoTracking()
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(HiringManager hiringManager, CancellationToken cancellationToken)
    {
        _db.HiringManagers.Add(hiringManager);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(HiringManager hiringManager, CancellationToken cancellationToken)
    {
        _db.HiringManagers.Update(hiringManager);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(HiringManager hiringManager, CancellationToken cancellationToken)
    {
        _db.HiringManagers.Remove(hiringManager);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToJobRequisitionsAsync(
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

    public async Task RemoveFromJobRequisitionsAsync(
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

}
