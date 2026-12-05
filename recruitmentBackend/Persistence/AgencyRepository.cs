
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class AgencyRepository : IAgencyRepository
{
    private readonly ApplicationDbContext _db;

    public AgencyRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Agency?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Agencys
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Agency>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Agencys
            .AsNoTracking()
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Agency agency, CancellationToken cancellationToken)
    {
        _db.Agencys.Add(agency);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Agency agency, CancellationToken cancellationToken)
    {
        _db.Agencys.Update(agency);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Agency agency, CancellationToken cancellationToken)
    {
        _db.Agencys.Remove(agency);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.AgencyRecruiters
            .Where(agencyRecruiter =>
                request.ChildIds.Contains(agencyRecruiter.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    agencyRecruiter =>
                        EF.Property<Guid?>(
                            agencyRecruiter,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.AgencyRecruiters
            .Where(agencyRecruiter =>
                request.ChildIds.Contains(agencyRecruiter.Id) &&
                EF.Property<Guid?>(
                    agencyRecruiter,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    agencyRecruiter =>
                        EF.Property<Guid?>(
                            agencyRecruiter,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToVendorAgreementsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.VendorAgreements
            .Where(vendorAgreement =>
                request.ChildIds.Contains(vendorAgreement.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    vendorAgreement =>
                        EF.Property<Guid?>(
                            vendorAgreement,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromVendorAgreementsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.VendorAgreements
            .Where(vendorAgreement =>
                request.ChildIds.Contains(vendorAgreement.Id) &&
                EF.Property<Guid?>(
                    vendorAgreement,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    vendorAgreement =>
                        EF.Property<Guid?>(
                            vendorAgreement,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToBackgroundChecksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.BackgroundChecks
            .Where(backgroundCheck =>
                request.ChildIds.Contains(backgroundCheck.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    backgroundCheck =>
                        EF.Property<Guid?>(
                            backgroundCheck,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromBackgroundChecksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.BackgroundChecks
            .Where(backgroundCheck =>
                request.ChildIds.Contains(backgroundCheck.Id) &&
                EF.Property<Guid?>(
                    backgroundCheck,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    backgroundCheck =>
                        EF.Property<Guid?>(
                            backgroundCheck,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
